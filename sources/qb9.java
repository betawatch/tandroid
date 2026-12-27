// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qb9 extends ai0 implements m28, ypd {
    public vmd A0;
    public Paint B0;
    public final o71 C0;
    public final RectF D0;
    public final vk2 E0;
    public boolean F0;
    public ege G0;
    public TLRPC.Chat H;
    public xfe H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public xz2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final o71 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public vmd P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public z09 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public wd1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public vn8 f;
    public int f0;
    public boolean g0;
    public CharSequence h;
    public int h0;
    public final int i0;
    public int j0;
    public int k0;
    public StaticLayout l0;
    public boolean[] m0;
    public final ImageReceiver n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final go q0;
    public final je0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final bqd w;
    public final nn w0;
    public TLRPC.TL_sponsoredPeer x;
    public final nn x0;
    public TLRPC.User y;
    public final bpb y0;
    public final RectF z0;

    public qb9(Context context, bqd bqdVar) {
        super(context);
        this.Q = aee.w0;
        this.i0 = an.M(19.0f);
        this.q0 = new go(this, 0L, 350L, c93.h);
        this.y0 = new bpb(null, false);
        this.z0 = new RectF();
        this.C0 = new o71(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new o71(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = hrd.b;
        this.w = bqdVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.p0(an.M(23.0f));
        this.r = new je0((bqd) null);
        vk2 vk2Var = new vk2(21, bqdVar, context);
        this.E0 = vk2Var;
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(3);
        addView(vk2Var);
        nn nnVar = new nn(an.M(20.0f), this);
        this.w0 = nnVar;
        nnVar.setCallback(this);
        nn nnVar2 = new nn(an.M(20.0f), this);
        this.x0 = nnVar2;
        nnVar2.setCallback(this);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t9));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.j6));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            invalidate();
            return;
        }
        if (i == q28.o3) {
            TLRPC.User user = this.y;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.Q;
            if (user == null) {
                TLRPC.Chat chat = this.H;
                if (chat == null) {
                    xz2 xz2Var = this.J;
                    if (xz2Var == null) {
                        return;
                    }
                    if (this.p0 && xz2Var.m != null) {
                        requirementToContact = wp7.w1(i3).T2(this.J.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.p0) {
                requirementToContact = wp7.w1(i3).T2(this.y.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.r0 == z && this.s0 == cm3.j(requirementToContact)) {
                return;
            }
            this.r0 = z;
            this.s0 = cm3.j(requirementToContact);
            invalidate();
        }
    }

    public TLRPC.Chat getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public TLRPC.User getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        q28.e().b(this, q28.r4);
        if (this.p0) {
            q28.e().b(this, q28.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        q28.e().n(this, q28.r4);
        if (this.p0) {
            q28.e().n(this, q28.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        z09 z09Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        bqd bqdVar = this.w;
        if (z) {
            Paint c = (!this.I0 || bqdVar == null) ? null : bqdVar.c("paintDivider");
            if (c == null) {
                c = fqd.h0;
            }
            Paint paint = c;
            if (oo6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - an.M(an.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(an.M(an.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.U) {
            ai0.o(this.V, this.W, fqd.X0);
            fqd.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = oo6.a0;
            nn nnVar = this.w0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.R + an.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.R - an.M(3.0f)) - nnVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - an.M(3.0f)) - nnVar.s);
                ai0.p(nnVar, ceil, ((this.T.getHeight() - nnVar.s) / 2.0f) + this.S);
                nnVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.R, this.S);
                this.T.draw(canvas2);
                canvas2.restore();
                boolean z3 = oo6.a0;
                nn nnVar2 = this.x0;
                ai0.p(nnVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - an.M(3.0f)) - nnVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - an.M(3.0f)) - nnVar2.s) : (int) (this.T.getLineRight(0) + this.R + an.M(f)), ((this.T.getHeight() - nnVar2.s) / 2.0f) + this.S);
                nnVar2.draw(canvas2);
                if (this.o0) {
                    vaa vaaVar = fqd.f1;
                    int M = oo6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - an.M(f)) - vaaVar.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - an.M(f)) - vaaVar.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + an.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    vaaVar.getClass();
                    ai0.p(vaaVar, M, ((height - an.M(16.0f)) / 2.0f) + f6);
                    vaaVar.draw(canvas2);
                }
            }
            f = 6.0f;
            ai0.p(nnVar, ceil, ((this.T.getHeight() - nnVar.s) / 2.0f) + this.S);
            nnVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = oo6.a0;
            nn nnVar22 = this.x0;
            ai0.p(nnVar22, !z32 ? this.T.getLineLeft(0) == 0.0f ? (this.R - an.M(3.0f)) - nnVar22.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - an.M(3.0f)) - nnVar22.s) : (int) (this.T.getLineRight(0) + this.R + an.M(f)), ((this.T.getHeight() - nnVar22.s) / 2.0f) + this.S);
            nnVar22.draw(canvas2);
            if (this.o0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.A0 == null || this.B0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = fqd.u0(fqd.xi, bqdVar);
            this.B0.setColor(fqd.q1(0.1f, u0));
            int M2 = an.M(12.66f) + ((int) this.A0.j());
            int M3 = an.M(17.33f);
            float M4 = oo6.a0 ? an.M(12.0f) : cz6.z(12.0f, getWidth(), M2);
            int i = this.S;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.z0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-an.M(f), -an.M(f));
            canvas2.save();
            float a = this.C0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.S);
            RectF rectF2 = an.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.B0);
            this.A0.c(an.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.v0 != null) {
            canvas2.save();
            canvas2.translate(this.u0 + this.e0, an.M(this.Q0 ? 35.0f : 33.0f) + this.f0);
            this.v0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.l0;
        int i2 = this.i0;
        if (staticLayout2 != null) {
            int M5 = this.j0 - an.M(5.5f);
            float M6 = an.M(11.0f) + M5 + this.k0;
            float M7 = an.M(23.0f) + i2;
            RectF rectF3 = this.D0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = an.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, wp7.w1(this.Q).t2(this.K, 0L, null) ? fqd.v0 : fqd.t0);
            canvas2.save();
            canvas2.translate(this.j0, an.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            wd1 wd1Var = this.b0;
            int v0 = fqd.v0(null, fqd.O8, false);
            int v02 = fqd.v0(null, fqd.Q8, false);
            wd1Var.g.setColor(v0);
            f3a f3aVar = wd1Var.e;
            if (f3aVar != null) {
                fqd.G1(f3aVar, v02, true);
            }
            RectF rectF4 = an.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, an.M(f4) + i2);
            rectF4.inset(-an.M(f2), -an.M(f5));
            wd1 wd1Var2 = this.b0;
            wd1Var2.i = false;
            wd1Var2.c = 0;
            wd1Var2.a(rectF4);
            wd1 wd1Var3 = this.b0;
            wd1Var3.n = true;
            wd1Var3.c(canvas2, wd1Var3.g);
            f3a f3aVar2 = wd1Var3.e;
            if (f3aVar2 != null) {
                f3aVar2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, an.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            TLRPC.Chat chat = this.H;
            bpb bpbVar = this.y0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.y;
                if (user != null) {
                    epb.h(user.id, canvas2, imageReceiver, bpbVar);
                } else if (chat != null) {
                    if (xg2.Y(chat)) {
                        Drawable drawable = fqd.P0;
                        RectF rectF5 = bpbVar.F;
                        RectF rectF6 = bpbVar.F;
                        rx3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    epb.h(-this.H.id, canvas2, imageReceiver, bpbVar);
                } else {
                    imageReceiver.j0(bpbVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                vn8 vn8Var = this.f;
                if (vn8Var == null) {
                    vn8Var = new vn8();
                    this.f = vn8Var;
                }
                RectF rectF7 = bpbVar.F;
                RectF rectF8 = bpbVar.F;
                vn8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.j0(rectF8);
                imageReceiver.g(canvas2);
                canvas2.restore();
            }
        }
        float e = this.q0.e(this.r0);
        if (e > 0.0f) {
            float r = imageReceiver.r() + an.M(14.0f);
            float q = imageReceiver.q() + an.M(f2);
            canvas2.save();
            fqd.q0.setColor(fqd.u0(fqd.X5, bqdVar));
            canvas2.drawCircle(q, r, an.M(11.33f) * e, fqd.q0);
            z09 z09Var2 = this.S0;
            if (z09Var2 == null) {
                z09Var = new z09(fqd.uk, fqd.vk, -1, -1, this.w);
                this.S0 = z09Var;
            } else {
                z09Var = z09Var2;
            }
            z09Var.d((int) (q - an.M(10.0f)), 0.0f, (int) (r - an.M(10.0f)), (int) (an.M(10.0f) + q), 0.0f, (int) (an.M(10.0f) + r));
            canvas2.drawCircle(q, r, an.M(10.0f) * e, this.S0.f);
            if (this.T0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.T0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.T0.setBounds((int) (q - (((r6.getIntrinsicWidth() / f3) * 0.875f) * e)), (int) (r - (((this.T0.getIntrinsicHeight() / f3) * 0.875f) * e)), (int) (((this.T0.getIntrinsicWidth() / f3) * 0.875f * e) + q), (int) (((this.T0.getIntrinsicHeight() / f3) * 0.875f * e) + r));
            this.T0.setAlpha((int) (e * 255.0f));
            this.T0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.t0 || this.P0 == null) {
            return;
        }
        float M8 = an.M(28.0f) + this.P0.c;
        float M9 = oo6.a0 ? an.M(15.0f) : (getWidth() - M8) - an.M(15.0f);
        float M10 = an.M(28.0f);
        int v03 = fqd.v0(null, fqd.xi, false);
        Paint paint2 = this.N0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.O0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.M0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.P0.c(M9 + an.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.n0) {
            sb.append(", ");
            sb.append(oo6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        vk2 vk2Var = this.E0;
        if (vk2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(vk2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        vk2 vk2Var = this.E0;
        if (vk2Var != null) {
            int M = oo6.a0 ? (i3 - i) - an.M(42.0f) : an.M(42.0f);
            int M2 = an.M(36.0f);
            vk2Var.layout(M, M2, vk2Var.getMeasuredWidth() + M, vk2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            r();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vk2 vk2Var = this.E0;
        if (vk2Var != null) {
            vk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.Q0 ? an.M(56.0f) : an.M(60.0f) + (this.P ? 1 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r6.i == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
    
        if (r6.i == false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wd1 wd1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            o71 o71Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                o71Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (o71Var.i) {
                        this.G0.a(this.y);
                    }
                    o71Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    o71Var.c(false);
                    return true;
                }
            }
            if (!contains) {
            }
            return true;
        }
        if (this.x != null && this.H0 != null) {
            boolean contains2 = this.z0.contains(motionEvent.getX(), motionEvent.getY());
            int action2 = motionEvent.getAction();
            o71 o71Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                o71Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (o71Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    o71Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    o71Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((wd1Var = this.b0) == null || !wd1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final void r() {
        TLRPC.Chat O0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        TLRPC.UserStatus userStatus;
        int i;
        int M;
        this.U = false;
        this.n0 = false;
        this.o0 = false;
        TLRPC.EncryptedChat encryptedChat = this.I;
        int i2 = this.Q;
        if (encryptedChat != null) {
            this.U = true;
            this.K = cm3.E(encryptedChat.id);
            if (oo6.a0) {
                this.V = (getMeasuredWidth() - an.M(an.C + 2)) - fqd.X0.getIntrinsicWidth();
                this.R = an.M(11.0f);
            } else {
                this.V = an.M(an.C);
                this.R = fqd.X0.getIntrinsicWidth() + an.M(r2 + 4);
            }
            this.W = an.M(22.0f);
            w(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.H;
            if (chat != null) {
                this.K = -chat.id;
                this.n0 = chat.verified;
                if (chat.monoforum && (O0 = wp7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = O0.verified;
                }
                if (oo6.a0) {
                    this.R = an.M(11.0f);
                } else {
                    this.R = an.M(an.C);
                }
                w(this.n0, null, this.H, false);
            } else {
                TLRPC.User user = this.y;
                if (user != null) {
                    this.K = user.id;
                    if (oo6.a0) {
                        this.R = an.M(11.0f);
                    } else {
                        this.R = an.M(an.C);
                    }
                    this.W = an.M(21.0f);
                    TLRPC.User user2 = this.y;
                    boolean z = user2 != null && this.I == null && !this.O && wp7.w1(i2).v2(user2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        wp7.w1(i2);
                    }
                    w(this.n0, this.y, null, false);
                    if (this.o0) {
                        fqd.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (oo6.a0) {
                        this.R = an.M(11.0f);
                    } else {
                        this.R = an.M(an.C);
                    }
                    if (this.b0 == null) {
                        wd1 wd1Var = new wd1(this);
                        this.b0 = wd1Var;
                        wd1Var.h = new e89(this, (byte) 5);
                    }
                }
            }
        }
        if (oo6.a0) {
            this.u0 = an.M(11.0f);
        } else {
            this.u0 = an.M(an.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(oo6.M0(2131745397, null)).append((CharSequence) " i");
                gr2 gr2Var = new gr2(R.drawable.ic_ab_other, 0);
                gr2Var.L = 0.55f;
                gr2Var.M = 0.55f;
                gr2Var.K = 0.7f;
                gr2Var.r = -an.M(2.0f);
                gr2Var.s = 0.0f;
                append.setSpan(gr2Var, append.length() - 1, append.length(), 33);
                this.A0 = new vmd(append, 12.0f, null);
            }
            if (this.B0 == null) {
                this.B0 = new Paint(1);
            }
        }
        CharSequence charSequence2 = this.h;
        CharSequence charSequence3 = charSequence2;
        if (charSequence2 == null) {
            charSequence3 = null;
        }
        TLRPC.Chat chat2 = this.H;
        bqd bqdVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat O02 = wp7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (O02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.V(O02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131747981, null));
                    spannableStringBuilder.setSpan(new xn4(oo6.M0(2131747981, null), fqd.s6, bqdVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = an.G2(an.E2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = an.G2(an.E2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.y;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = an.G2(an.E2(nee.r(user3)));
            }
        }
        CharSequence O2 = an.O2(charSequence4);
        if (TextUtils.isEmpty(O2)) {
            TLRPC.User user4 = this.y;
            O2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? oo6.M0(2131748970, null) : uwb.k(new StringBuilder("+"), this.y.phone, wm8.g());
        }
        if (this.I0) {
            if (this.J0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.J0 = textPaint2;
                textPaint2.setTypeface(an.o());
            }
            this.J0.setTextSize(an.M(this.Q0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.I;
            TextPaint textPaint3 = this.J0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(fqd.u0(fqd.T8, bqdVar));
            } else {
                textPaint3.setColor(fqd.u0(fqd.R8, bqdVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? fqd.B0 : fqd.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (oo6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - an.M(an.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - an.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= fqd.X0.getIntrinsicWidth() + an.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M2 = an.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M2;
            this.a0 = i3;
            if (oo6.a0) {
                this.R += M2;
            }
        }
        if (this.J != null) {
            int measureText = (int) (fqd.I0.measureText(oo6.M0(2131748816, null)) + 1.0f);
            this.c0 = new StaticLayout(oo6.M0(2131748816, null), fqd.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (oo6.a0) {
                this.d0 = an.M(16.0f) + an.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - an.M(19.0f)) - an.M(16.0f);
            }
            i3 = g09.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int X0 = wp7.w1(i2).X0((TLRPC.Dialog) wp7.w1(i2).W.f(this.K));
            if (X0 != 0) {
                this.h0 = X0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(X0);
                this.k0 = Math.max(an.M(12.0f), (int) Math.ceil(fqd.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, fqd.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = an.M(18.0f) + this.k0;
                this.a0 -= M3;
                paddingRight -= M3;
                if (oo6.a0) {
                    this.j0 = an.M(19.0f);
                    this.R += M3;
                    this.u0 += M3;
                } else {
                    this.j0 = (getMeasuredWidth() - this.k0) - an.M(19.0f);
                }
            } else {
                this.h0 = 0;
                this.l0 = null;
            }
        } else {
            this.h0 = 0;
            this.l0 = null;
        }
        int i4 = paddingRight;
        nn nnVar = this.w0;
        boolean d = nnVar.d();
        int i5 = nnVar.s;
        if (!d) {
            if (oo6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        nn nnVar2 = this.x0;
        if (!nnVar2.d() && !oo6.a0) {
            this.a0 -= nnVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = fqd.f1.getIntrinsicWidth() + an.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (oo6.a0) {
                this.R += intrinsicWidth;
            }
        }
        int i6 = this.a0;
        if (i6 < 0) {
            this.a0 = 0;
            i6 = 0;
        }
        float M4 = i6 - an.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(O2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = o24.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = fqd.N0;
        TLRPC.Chat chat3 = this.H;
        if (chat3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                TLRPC.User user5 = this.y;
                if (user5 == null) {
                    charSequence = null;
                } else if (wp7.O2(user5)) {
                    charSequence = oo6.M0(2131743774, null);
                } else {
                    TLRPC.User user6 = this.y;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? oo6.H(' ', "BotUsersShort", i8) : oo6.M0(2131753111, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = oo6.M0(2131743065, null);
                        } else if (nee.C(j)) {
                            charSequence = oo6.M0(2131745117, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = oo6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = fqd.M0;
                            }
                            TLRPC.User user7 = this.y;
                            if (user7 != null && (user7.id == aee.h(i2).e() || ((userStatus = this.y.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = fqd.M0;
                                charSequence = oo6.M0(2131747391, null);
                            }
                        }
                    }
                }
            }
            if (this.O || nee.B(this.y)) {
                this.S = an.M(20.0f);
                charSequence = null;
            }
        } else {
            if (xg2.Y(chat3)) {
                charSequence = oo6.M0(2131751913, null).toLowerCase();
            } else {
                boolean V = xg2.V(this.H);
                TLRPC.Chat chat4 = this.H;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? oo6.H(',', "Subscribers", i9) : !xg2.t0(chat4) ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131752247, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? oo6.H(',', "Members", i10) : chat4.has_geo ? oo6.M0(2131748281, null) : xg2.p0(chat4) ? oo6.M0(2131747982, null) : !xg2.t0(this.H) ? oo6.M0(2131748280, null).toLowerCase() : oo6.M0(2131748277, null).toLowerCase();
                }
            }
            this.S = an.M(19.0f);
        }
        if (this.I0) {
            TextPaint textPaint6 = this.K0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.K0 = textPaint6;
            }
            textPaint6.setTextSize(an.M(this.Q0 ? 13.0f : 15.0f));
            if (textPaint5 == fqd.N0) {
                this.K0.setColor(fqd.u0(fqd.u6, bqdVar));
            } else if (textPaint5 == fqd.M0) {
                this.K0.setColor(fqd.u0(fqd.j6, bqdVar));
            }
            textPaint5 = this.K0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.S = an.M(20.0f);
            this.v0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - an.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.v0 = staticLayout;
            this.S = an.M(9.0f);
            this.W -= an.M(10.0f);
        }
        if (oo6.a0) {
            M = (getMeasuredWidth() - an.M(57.0f)) - getPaddingRight();
        } else {
            M = an.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, an.M(this.Q0 ? 6.0f : 7.0f), an.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, an.M(this.Q0 ? 44.0f : 46.0f) + an.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = oo6.a0;
        StaticLayout staticLayout2 = this.T;
        if (z2) {
            if (staticLayout2.getLineCount() > 0 && this.T.getLineLeft(0) == 0.0f) {
                double ceil = Math.ceil(this.T.getLineWidth(0));
                double d2 = this.a0;
                if (ceil < d2) {
                    this.R = (int) ((d2 - ceil) + this.R);
                }
            }
            StaticLayout staticLayout3 = this.v0;
            if (staticLayout3 != null && staticLayout3.getLineCount() > 0 && this.v0.getLineLeft(0) == 0.0f) {
                double ceil2 = Math.ceil(this.v0.getLineWidth(0));
                double d3 = i;
                if (ceil2 < d3) {
                    this.u0 = (int) ((d3 - ceil2) + this.u0);
                }
            }
        } else {
            if (staticLayout2.getLineCount() > 0 && this.T.getLineRight(0) == this.a0) {
                double ceil3 = Math.ceil(this.T.getLineWidth(0));
                double d4 = this.a0;
                if (ceil3 < d4) {
                    this.R = (int) (this.R - (d4 - ceil3));
                }
            }
            StaticLayout staticLayout4 = this.v0;
            if (staticLayout4 != null && staticLayout4.getLineCount() > 0 && this.v0.getLineRight(0) == i) {
                double ceil4 = Math.ceil(this.v0.getLineWidth(0));
                double d5 = i;
                if (ceil4 < d5) {
                    this.u0 = (int) (this.u0 - (d5 - ceil4));
                }
            }
        }
        this.R = getPaddingLeft() + this.R;
        this.u0 = getPaddingLeft() + this.u0;
        this.V = getPaddingLeft() + this.V;
        if (this.Q0) {
            this.R = an.M(1.0f) + this.R;
            this.S = an.M(1.0f) + this.S;
        }
    }

    public final void s(boolean z, boolean z2) {
        vk2 vk2Var = this.E0;
        if (vk2Var == null) {
            return;
        }
        vk2Var.a(z, z2);
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(xfe xfeVar) {
        this.H0 = xfeVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        vmd vmdVar = this.P0;
        if (vmdVar == null) {
            vmdVar = new vmd(oo6.M0(2131752966, null), 14.0f, an.o());
            this.P0 = vmdVar;
        }
        if (z) {
            i = an.M(30.0f) + ((int) vmdVar.c);
        } else {
            i = 0;
        }
        if (oo6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.t0 = z;
        this.M0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.R0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.s = charSequence;
        u(0);
    }

    public final void t(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof TLRPC.User;
        int i = this.Q;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z3) {
            this.y = (TLRPC.User) obj;
            this.H = null;
            this.J = null;
            TL_account.RequirementToContact T2 = this.p0 ? wp7.w1(i).T2(this.y.id) : null;
            this.r0 = T2 instanceof TL_account.requirementToContactPremium;
            this.s0 = cm3.j(T2);
            setOpenBotButton(this.F0 && this.y.bot_has_main_app);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.H = chat;
            this.y = null;
            this.J = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.r0 = false;
            this.s0 = cm3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof xz2) {
            xz2 xz2Var = (xz2) obj;
            this.J = xz2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && xz2Var.m != null) {
                requirementToContact = wp7.w1(i).T2(this.J.m.id);
            }
            this.r0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.s0 = cm3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        u(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(int i) {
        Drawable drawable;
        int M;
        TLRPC.Dialog dialog;
        String i2;
        boolean z;
        TLRPC.User user;
        TLRPC.FileLocation fileLocation;
        Drawable drawable2;
        TLRPC.User user2 = this.y;
        ImageReceiver imageReceiver = this.n;
        je0 je0Var = this.r;
        int i3 = this.Q;
        TLRPC.FileLocation fileLocation2 = null;
        if (user2 != null) {
            je0Var.q(user2);
            if (nee.B(this.y)) {
                je0Var.f(12);
                imageReceiver.c0(null, null, je0Var, null, null, 0);
            } else if (this.O) {
                je0Var.f(1);
                imageReceiver.c0(null, null, je0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation2 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        imageReceiver.Z(mz5.m(i3, 1, user3), "50_50", mz5.m(aee.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                    }
                }
                drawable2 = je0Var;
                imageReceiver.Z(mz5.m(i3, 1, user3), "50_50", mz5.m(aee.w0, 2, this.y), "50_50", drawable2, this.y, 0);
            }
        } else {
            TLRPC.Chat chat = this.H;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    fileLocation2 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        if (chat.monoforum) {
                            je0Var.p(chat);
                            imageReceiver.Z(mz5.m(i3, 1, this.H), "50_50", mz5.m(aee.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            ix4.o(i3, chat, je0Var, imageReceiver);
                        }
                    }
                }
                drawable = je0Var;
                if (chat.monoforum) {
                }
            } else {
                xz2 xz2Var = this.J;
                if (xz2Var != null) {
                    je0Var.j(0L, xz2Var.i, xz2Var.j, null);
                    imageReceiver.c0(null, null, je0Var, null, null, 0);
                } else {
                    je0Var.j(0L, null, null, null);
                    imageReceiver.c0(null, null, je0Var, null, null, 0);
                }
            }
        }
        if (xg2.Y(this.H)) {
            int M2 = an.M(46.0f);
            Rect rect = rx3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.H;
            if (chat2 == null || !chat2.monoforum) {
                M = an.M(this.R0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.p0(M);
        if (i != 0) {
            int i4 = wp7.A5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.H == null)) && ((fileLocation = this.N) == null ? fileLocation2 != null : !(fileLocation2 != null && fileLocation.volume_id == fileLocation2.volume_id && fileLocation.local_id == fileLocation2.local_id));
            if (!z2 && (i & 4) != 0 && (user = this.y) != null) {
                TLRPC.UserStatus userStatus = user.status;
                if ((userStatus != null ? userStatus.expires : 0) != this.M) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                TLRPC.User user4 = this.y;
                if (user4 == null) {
                    TLRPC.Chat chat3 = this.H;
                    if (chat3 != null) {
                        z = chat3.verified;
                    }
                } else {
                    z = user4.verified;
                }
                w(z, user4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    TLRPC.Chat chat4 = this.H;
                    i2 = chat4.monoforum ? ix4.i(i3, chat4, false) : chat4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) wp7.w1(i3).W.f(this.K)) == null || wp7.w1(i3).X0(dialog) == this.h0) ? z2 : true)) {
                return;
            }
        }
        TLRPC.User user5 = this.y;
        if (user5 != null) {
            TLRPC.UserStatus userStatus2 = user5.status;
            if (userStatus2 != null) {
                this.M = userStatus2.expires;
            } else {
                this.M = 0;
            }
            this.L = this.y.first_name + this.y.last_name;
        } else {
            TLRPC.Chat chat5 = this.H;
            if (chat5 != null) {
                this.L = chat5.monoforum ? ix4.i(i3, chat5, false) : chat5.title;
            }
        }
        this.N = fileLocation2;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            r();
        }
        postInvalidate();
    }

    @Override // ypd
    public final void updateColors() {
        int i = this.U0;
        int i2 = hrd.b;
        if (i == i2) {
            if (this.T == null || getMeasuredWidth() <= 0) {
                return;
            }
            r();
            return;
        }
        this.U0 = i2;
        try {
            u(0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = oo6.a0;
        nn nnVar = this.x0;
        nnVar.a = z3;
        int i = this.Q;
        bqd bqdVar = this.w;
        if (user == null || this.I != null || this.O || !wp7.w1(i).v2(user.id)) {
            if (this.L0) {
                if (z) {
                    nnVar.g(new jr2(fqd.c1, fqd.g1, 0, 0), z2);
                    nnVar.k(null);
                } else if (user != null && !this.O && cm3.f(user.emoji_status) != 0) {
                    nnVar.j(cm3.f(user.emoji_status), z2);
                    nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
                }
            }
            if (!this.L0 || chat == null || this.O || cm3.f(chat.emoji_status) == 0) {
                if (this.L0 && user != null && !this.O) {
                    wp7.w1(i);
                    if (wp7.J2(user)) {
                        nnVar.g(a19.d().e, z2);
                        nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
                    }
                }
                nnVar.g(null, z2);
                nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
            } else {
                nnVar.j(cm3.f(chat.emoji_status), z2);
                nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
            }
        } else {
            nnVar.g(null, z2);
            nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
        }
        long c = user != null ? cm3.c(user) : chat != null ? cm3.c(chat) : 0L;
        nn nnVar2 = this.w0;
        if (c == 0 || this.O) {
            nnVar2.g(null, z2);
        } else {
            nnVar2.j(c, z2);
        }
        nnVar2.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
    }
}

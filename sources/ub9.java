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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ub9 extends di0 implements r28, w6c {
    public t3c A0;
    public Paint B0;
    public final t71 C0;
    public final RectF D0;
    public final dl2 E0;
    public boolean F0;
    public cxc G0;
    public TLRPC.Chat H;
    public vwc H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public e03 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final t71 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public t3c P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public d19 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public be1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public zn8 f;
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
    public final io q0;
    public final le0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final z6c w;
    public final pn w0;
    public TLRPC.TL_sponsoredPeer x;
    public final pn x0;
    public TLRPC.User y;
    public final ipb y0;
    public final RectF z0;

    public ub9(Context context, z6c z6cVar) {
        super(context);
        this.Q = yuc.w0;
        this.i0 = cn.M(19.0f);
        this.q0 = new io(this, 0L, 350L, k93.h);
        this.y0 = new ipb(null, false);
        this.z0 = new RectF();
        this.C0 = new t71(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new t71(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = f8c.b;
        this.w = z6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.p0(cn.M(23.0f));
        this.r = new le0((z6c) null);
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.E0 = dl2Var;
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        addView(dl2Var);
        pn pnVar = new pn(cn.M(20.0f), this);
        this.w0 = pnVar;
        pnVar.setCallback(this);
        pn pnVar2 = new pn(cn.M(20.0f), this);
        this.x0 = pnVar2;
        pnVar2.setCallback(this);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.j6));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            invalidate();
            return;
        }
        if (i == v28.o3) {
            TLRPC.User user = this.y;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.Q;
            if (user == null) {
                TLRPC.Chat chat = this.H;
                if (chat == null) {
                    e03 e03Var = this.J;
                    if (e03Var == null) {
                        return;
                    }
                    if (this.p0 && e03Var.m != null) {
                        requirementToContact = cq7.w1(i3).T2(this.J.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.p0) {
                requirementToContact = cq7.w1(i3).T2(this.y.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.r0 == z && this.s0 == im3.j(requirementToContact)) {
                return;
            }
            this.r0 = z;
            this.s0 = im3.j(requirementToContact);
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
        v28.e().b(this, v28.r4);
        if (this.p0) {
            v28.e().b(this, v28.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        v28.e().n(this, v28.r4);
        if (this.p0) {
            v28.e().n(this, v28.o3);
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
        d19 d19Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        z6c z6cVar = this.w;
        if (z) {
            Paint c = (!this.I0 || z6cVar == null) ? null : z6cVar.c("paintDivider");
            if (c == null) {
                c = d7c.h0;
            }
            Paint paint = c;
            if (uo6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - cn.M(cn.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(cn.M(cn.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.U) {
            di0.o(this.V, this.W, d7c.X0);
            d7c.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = uo6.a0;
            pn pnVar = this.w0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.R + cn.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.R - cn.M(3.0f)) - pnVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cn.M(3.0f)) - pnVar.s);
                di0.p(pnVar, ceil, ((this.T.getHeight() - pnVar.s) / 2.0f) + this.S);
                pnVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.R, this.S);
                this.T.draw(canvas2);
                canvas2.restore();
                boolean z3 = uo6.a0;
                pn pnVar2 = this.x0;
                di0.p(pnVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - cn.M(3.0f)) - pnVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cn.M(3.0f)) - pnVar2.s) : (int) (this.T.getLineRight(0) + this.R + cn.M(f)), ((this.T.getHeight() - pnVar2.s) / 2.0f) + this.S);
                pnVar2.draw(canvas2);
                if (this.o0) {
                    cba cbaVar = d7c.f1;
                    int M = uo6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - cn.M(f)) - cbaVar.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cn.M(f)) - cbaVar.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + cn.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    cbaVar.getClass();
                    di0.p(cbaVar, M, ((height - cn.M(16.0f)) / 2.0f) + f6);
                    cbaVar.draw(canvas2);
                }
            }
            f = 6.0f;
            di0.p(pnVar, ceil, ((this.T.getHeight() - pnVar.s) / 2.0f) + this.S);
            pnVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = uo6.a0;
            pn pnVar22 = this.x0;
            di0.p(pnVar22, !z32 ? this.T.getLineLeft(0) == 0.0f ? (this.R - cn.M(3.0f)) - pnVar22.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cn.M(3.0f)) - pnVar22.s) : (int) (this.T.getLineRight(0) + this.R + cn.M(f)), ((this.T.getHeight() - pnVar22.s) / 2.0f) + this.S);
            pnVar22.draw(canvas2);
            if (this.o0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.A0 == null || this.B0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = d7c.u0(d7c.xi, z6cVar);
            this.B0.setColor(d7c.q1(0.1f, u0));
            int M2 = cn.M(12.66f) + ((int) this.A0.j());
            int M3 = cn.M(17.33f);
            float M4 = uo6.a0 ? cn.M(12.0f) : jz6.z(12.0f, getWidth(), M2);
            int i = this.S;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.z0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-cn.M(f), -cn.M(f));
            canvas2.save();
            float a = this.C0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.S);
            RectF rectF2 = cn.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.B0);
            this.A0.c(cn.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.v0 != null) {
            canvas2.save();
            canvas2.translate(this.u0 + this.e0, cn.M(this.Q0 ? 35.0f : 33.0f) + this.f0);
            this.v0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.l0;
        int i2 = this.i0;
        if (staticLayout2 != null) {
            int M5 = this.j0 - cn.M(5.5f);
            float M6 = cn.M(11.0f) + M5 + this.k0;
            float M7 = cn.M(23.0f) + i2;
            RectF rectF3 = this.D0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = cn.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, cq7.w1(this.Q).t2(this.K, 0L, null) ? d7c.v0 : d7c.t0);
            canvas2.save();
            canvas2.translate(this.j0, cn.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            be1 be1Var = this.b0;
            int v0 = d7c.v0(null, d7c.O8, false);
            int v02 = d7c.v0(null, d7c.Q8, false);
            be1Var.g.setColor(v0);
            k3a k3aVar = be1Var.e;
            if (k3aVar != null) {
                d7c.G1(k3aVar, v02, true);
            }
            RectF rectF4 = cn.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, cn.M(f4) + i2);
            rectF4.inset(-cn.M(f2), -cn.M(f5));
            be1 be1Var2 = this.b0;
            be1Var2.i = false;
            be1Var2.c = 0;
            be1Var2.a(rectF4);
            be1 be1Var3 = this.b0;
            be1Var3.n = true;
            be1Var3.c(canvas2, be1Var3.g);
            k3a k3aVar2 = be1Var3.e;
            if (k3aVar2 != null) {
                k3aVar2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, cn.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            TLRPC.Chat chat = this.H;
            ipb ipbVar = this.y0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.y;
                if (user != null) {
                    lpb.h(user.id, canvas2, imageReceiver, ipbVar);
                } else if (chat != null) {
                    if (fh2.Y(chat)) {
                        Drawable drawable = d7c.P0;
                        RectF rectF5 = ipbVar.F;
                        RectF rectF6 = ipbVar.F;
                        wx3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    lpb.h(-this.H.id, canvas2, imageReceiver, ipbVar);
                } else {
                    imageReceiver.j0(ipbVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                zn8 zn8Var = this.f;
                if (zn8Var == null) {
                    zn8Var = new zn8();
                    this.f = zn8Var;
                }
                RectF rectF7 = ipbVar.F;
                RectF rectF8 = ipbVar.F;
                zn8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.j0(rectF8);
                imageReceiver.g(canvas2);
                canvas2.restore();
            }
        }
        float e = this.q0.e(this.r0);
        if (e > 0.0f) {
            float r = imageReceiver.r() + cn.M(14.0f);
            float q = imageReceiver.q() + cn.M(f2);
            canvas2.save();
            d7c.q0.setColor(d7c.u0(d7c.X5, z6cVar));
            canvas2.drawCircle(q, r, cn.M(11.33f) * e, d7c.q0);
            d19 d19Var2 = this.S0;
            if (d19Var2 == null) {
                d19Var = new d19(d7c.uk, d7c.vk, -1, -1, this.w);
                this.S0 = d19Var;
            } else {
                d19Var = d19Var2;
            }
            d19Var.d((int) (q - cn.M(10.0f)), 0.0f, (int) (r - cn.M(10.0f)), (int) (cn.M(10.0f) + q), 0.0f, (int) (cn.M(10.0f) + r));
            canvas2.drawCircle(q, r, cn.M(10.0f) * e, this.S0.f);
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
        float M8 = cn.M(28.0f) + this.P0.c;
        float M9 = uo6.a0 ? cn.M(15.0f) : (getWidth() - M8) - cn.M(15.0f);
        float M10 = cn.M(28.0f);
        int v03 = d7c.v0(null, d7c.xi, false);
        Paint paint2 = this.N0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.O0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.M0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.P0.c(M9 + cn.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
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
            sb.append(uo6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        dl2 dl2Var = this.E0;
        if (dl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(dl2Var.a.q);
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
        dl2 dl2Var = this.E0;
        if (dl2Var != null) {
            int M = uo6.a0 ? (i3 - i) - cn.M(42.0f) : cn.M(42.0f);
            int M2 = cn.M(36.0f);
            dl2Var.layout(M, M2, dl2Var.getMeasuredWidth() + M, dl2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            t();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        dl2 dl2Var = this.E0;
        if (dl2Var != null) {
            dl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.Q0 ? cn.M(56.0f) : cn.M(60.0f) + (this.P ? 1 : 0));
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
        be1 be1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            t71 t71Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                t71Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (t71Var.i) {
                        this.G0.a(this.y);
                    }
                    t71Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    t71Var.c(false);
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
            t71 t71Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                t71Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (t71Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    t71Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    t71Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((be1Var = this.b0) == null || !be1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(vwc vwcVar) {
        this.H0 = vwcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        t3c t3cVar = this.P0;
        if (t3cVar == null) {
            t3cVar = new t3c(uo6.M0(2131752966, null), 14.0f, cn.o());
            this.P0 = t3cVar;
        }
        if (z) {
            i = cn.M(30.0f) + ((int) t3cVar.c);
        } else {
            i = 0;
        }
        if (uo6.a0) {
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
        x(0);
    }

    public final void t() {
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
            this.K = im3.E(encryptedChat.id);
            if (uo6.a0) {
                this.V = (getMeasuredWidth() - cn.M(cn.C + 2)) - d7c.X0.getIntrinsicWidth();
                this.R = cn.M(11.0f);
            } else {
                this.V = cn.M(cn.C);
                this.R = d7c.X0.getIntrinsicWidth() + cn.M(r2 + 4);
            }
            this.W = cn.M(22.0f);
            y(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.H;
            if (chat != null) {
                this.K = -chat.id;
                this.n0 = chat.verified;
                if (chat.monoforum && (O0 = cq7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = O0.verified;
                }
                if (uo6.a0) {
                    this.R = cn.M(11.0f);
                } else {
                    this.R = cn.M(cn.C);
                }
                y(this.n0, null, this.H, false);
            } else {
                TLRPC.User user = this.y;
                if (user != null) {
                    this.K = user.id;
                    if (uo6.a0) {
                        this.R = cn.M(11.0f);
                    } else {
                        this.R = cn.M(cn.C);
                    }
                    this.W = cn.M(21.0f);
                    TLRPC.User user2 = this.y;
                    boolean z = user2 != null && this.I == null && !this.O && cq7.w1(i2).v2(user2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        cq7.w1(i2);
                    }
                    y(this.n0, this.y, null, false);
                    if (this.o0) {
                        d7c.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (uo6.a0) {
                        this.R = cn.M(11.0f);
                    } else {
                        this.R = cn.M(cn.C);
                    }
                    if (this.b0 == null) {
                        be1 be1Var = new be1(this);
                        this.b0 = be1Var;
                        be1Var.h = new s69(this, (byte) 7);
                    }
                }
            }
        }
        if (uo6.a0) {
            this.u0 = cn.M(11.0f);
        } else {
            this.u0 = cn.M(cn.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(uo6.M0(2131745397, null)).append((CharSequence) " i");
                nr2 nr2Var = new nr2(R.drawable.ic_ab_other, 0);
                nr2Var.L = 0.55f;
                nr2Var.M = 0.55f;
                nr2Var.K = 0.7f;
                nr2Var.r = -cn.M(2.0f);
                nr2Var.s = 0.0f;
                append.setSpan(nr2Var, append.length() - 1, append.length(), 33);
                this.A0 = new t3c(append, 12.0f, null);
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
        z6c z6cVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat O02 = cq7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (O02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.V(O02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131747981, null));
                    spannableStringBuilder.setSpan(new do4(uo6.M0(2131747981, null), d7c.s6, z6cVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = cn.G2(cn.E2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = cn.G2(cn.E2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.y;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = cn.G2(cn.E2(lvc.r(user3)));
            }
        }
        CharSequence N2 = cn.N2(charSequence4);
        if (TextUtils.isEmpty(N2)) {
            TLRPC.User user4 = this.y;
            N2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? uo6.M0(2131748970, null) : bxb.k(new StringBuilder("+"), this.y.phone, an8.g());
        }
        if (this.I0) {
            if (this.J0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.J0 = textPaint2;
                textPaint2.setTypeface(cn.o());
            }
            this.J0.setTextSize(cn.M(this.Q0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.I;
            TextPaint textPaint3 = this.J0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(d7c.u0(d7c.T8, z6cVar));
            } else {
                textPaint3.setColor(d7c.u0(d7c.R8, z6cVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? d7c.B0 : d7c.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (uo6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - cn.M(cn.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - cn.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= d7c.X0.getIntrinsicWidth() + cn.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M2 = cn.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M2;
            this.a0 = i3;
            if (uo6.a0) {
                this.R += M2;
            }
        }
        if (this.J != null) {
            int measureText = (int) (d7c.I0.measureText(uo6.M0(2131748816, null)) + 1.0f);
            this.c0 = new StaticLayout(uo6.M0(2131748816, null), d7c.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (uo6.a0) {
                this.d0 = cn.M(16.0f) + cn.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - cn.M(19.0f)) - cn.M(16.0f);
            }
            i3 = k09.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int X0 = cq7.w1(i2).X0((TLRPC.Dialog) cq7.w1(i2).W.f(this.K));
            if (X0 != 0) {
                this.h0 = X0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(X0);
                this.k0 = Math.max(cn.M(12.0f), (int) Math.ceil(d7c.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, d7c.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = cn.M(18.0f) + this.k0;
                this.a0 -= M3;
                paddingRight -= M3;
                if (uo6.a0) {
                    this.j0 = cn.M(19.0f);
                    this.R += M3;
                    this.u0 += M3;
                } else {
                    this.j0 = (getMeasuredWidth() - this.k0) - cn.M(19.0f);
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
        pn pnVar = this.w0;
        boolean d = pnVar.d();
        int i5 = pnVar.s;
        if (!d) {
            if (uo6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        pn pnVar2 = this.x0;
        if (!pnVar2.d() && !uo6.a0) {
            this.a0 -= pnVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = d7c.f1.getIntrinsicWidth() + cn.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (uo6.a0) {
                this.R += intrinsicWidth;
            }
        }
        int i6 = this.a0;
        if (i6 < 0) {
            this.a0 = 0;
            i6 = 0;
        }
        float M4 = i6 - cn.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(N2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = s24.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = d7c.N0;
        TLRPC.Chat chat3 = this.H;
        if (chat3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                TLRPC.User user5 = this.y;
                if (user5 == null) {
                    charSequence = null;
                } else if (cq7.O2(user5)) {
                    charSequence = uo6.M0(2131743774, null);
                } else {
                    TLRPC.User user6 = this.y;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? uo6.H(' ', "BotUsersShort", i8) : uo6.M0(2131753111, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = uo6.M0(2131743065, null);
                        } else if (lvc.C(j)) {
                            charSequence = uo6.M0(2131745117, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = uo6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = d7c.M0;
                            }
                            TLRPC.User user7 = this.y;
                            if (user7 != null && (user7.id == yuc.h(i2).e() || ((userStatus = this.y.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = d7c.M0;
                                charSequence = uo6.M0(2131747391, null);
                            }
                        }
                    }
                }
            }
            if (this.O || lvc.B(this.y)) {
                this.S = cn.M(20.0f);
                charSequence = null;
            }
        } else {
            if (fh2.Y(chat3)) {
                charSequence = uo6.M0(2131751913, null).toLowerCase();
            } else {
                boolean V = fh2.V(this.H);
                TLRPC.Chat chat4 = this.H;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? uo6.H(',', "Subscribers", i9) : !fh2.t0(chat4) ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131752247, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? uo6.H(',', "Members", i10) : chat4.has_geo ? uo6.M0(2131748281, null) : fh2.p0(chat4) ? uo6.M0(2131747982, null) : !fh2.t0(this.H) ? uo6.M0(2131748280, null).toLowerCase() : uo6.M0(2131748277, null).toLowerCase();
                }
            }
            this.S = cn.M(19.0f);
        }
        if (this.I0) {
            TextPaint textPaint6 = this.K0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.K0 = textPaint6;
            }
            textPaint6.setTextSize(cn.M(this.Q0 ? 13.0f : 15.0f));
            if (textPaint5 == d7c.N0) {
                this.K0.setColor(d7c.u0(d7c.u6, z6cVar));
            } else if (textPaint5 == d7c.M0) {
                this.K0.setColor(d7c.u0(d7c.j6, z6cVar));
            }
            textPaint5 = this.K0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.S = cn.M(20.0f);
            this.v0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - cn.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.v0 = staticLayout;
            this.S = cn.M(9.0f);
            this.W -= cn.M(10.0f);
        }
        if (uo6.a0) {
            M = (getMeasuredWidth() - cn.M(57.0f)) - getPaddingRight();
        } else {
            M = cn.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, cn.M(this.Q0 ? 6.0f : 7.0f), cn.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, cn.M(this.Q0 ? 44.0f : 46.0f) + cn.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = uo6.a0;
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
            this.R = cn.M(1.0f) + this.R;
            this.S = cn.M(1.0f) + this.S;
        }
    }

    public final void u(boolean z, boolean z2) {
        dl2 dl2Var = this.E0;
        if (dl2Var == null) {
            return;
        }
        dl2Var.a(z, z2);
    }

    @Override // w6c
    public final void updateColors() {
        int i = this.U0;
        int i2 = f8c.b;
        if (i == i2) {
            if (this.T == null || getMeasuredWidth() <= 0) {
                return;
            }
            t();
            return;
        }
        this.U0 = i2;
        try {
            x(0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
            TL_account.RequirementToContact T2 = this.p0 ? cq7.w1(i).T2(this.y.id) : null;
            this.r0 = T2 instanceof TL_account.requirementToContactPremium;
            this.s0 = im3.j(T2);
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
            this.s0 = im3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof e03) {
            e03 e03Var = (e03) obj;
            this.J = e03Var;
            this.H = null;
            this.y = null;
            if (this.p0 && e03Var.m != null) {
                requirementToContact = cq7.w1(i).T2(this.J.m.id);
            }
            this.r0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.s0 = im3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        x(0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        Drawable drawable;
        TLRPC.FileLocation fileLocation;
        int M;
        TLRPC.Dialog dialog;
        String i2;
        boolean z;
        TLRPC.User user;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        TLRPC.User user2 = this.y;
        ImageReceiver imageReceiver = this.n;
        int i3 = this.Q;
        le0 le0Var = this.r;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            le0Var.q(user2);
            if (lvc.B(this.y)) {
                le0Var.f(12);
                imageReceiver.c0(null, null, le0Var, null, null, 0);
            } else if (this.O) {
                le0Var.f(1);
                imageReceiver.c0(null, null, le0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.Z(tz5.m(i3, 1, user3), "50_50", tz5.m(yuc.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = le0Var;
                fileLocation = fileLocation3;
                imageReceiver.Z(tz5.m(i3, 1, user3), "50_50", tz5.m(yuc.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            TLRPC.Chat chat = this.H;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (chat.monoforum) {
                            le0Var.p(chat);
                            imageReceiver.Z(tz5.m(i3, 1, this.H), "50_50", tz5.m(yuc.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            nx4.o(i3, chat, le0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = le0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                e03 e03Var = this.J;
                if (e03Var != null) {
                    le0Var.j(0L, e03Var.i, e03Var.j, null);
                    imageReceiver.c0(null, null, le0Var, null, null, 0);
                } else {
                    le0Var.j(0L, null, null, null);
                    imageReceiver.c0(null, null, le0Var, null, null, 0);
                }
            }
        }
        if (fh2.Y(this.H)) {
            int M2 = cn.M(46.0f);
            Rect rect = wx3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.H;
            if (chat2 == null || !chat2.monoforum) {
                M = cn.M(this.R0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.p0(M);
        if (i != 0) {
            int i4 = cq7.A5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.H == null)) && ((fileLocation2 = this.N) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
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
                y(z, user4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    TLRPC.Chat chat4 = this.H;
                    i2 = chat4.monoforum ? nx4.i(i3, chat4, false) : chat4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) cq7.w1(i3).W.f(this.K)) == null || cq7.w1(i3).X0(dialog) == this.h0) ? z2 : true)) {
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
                this.L = chat5.monoforum ? nx4.i(i3, chat5, false) : chat5.title;
            }
        }
        this.N = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            t();
        }
        postInvalidate();
    }

    public final void y(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = uo6.a0;
        pn pnVar = this.x0;
        pnVar.a = z3;
        int i = this.Q;
        z6c z6cVar = this.w;
        if (user == null || this.I != null || this.O || !cq7.w1(i).v2(user.id)) {
            if (this.L0) {
                if (z) {
                    pnVar.g(new qr2(d7c.c1, d7c.g1, 0, 0), z2);
                    pnVar.k(null);
                } else if (user != null && !this.O && im3.f(user.emoji_status) != 0) {
                    pnVar.j(im3.f(user.emoji_status), z2);
                    pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
                }
            }
            if (!this.L0 || chat == null || this.O || im3.f(chat.emoji_status) == 0) {
                if (this.L0 && user != null && !this.O) {
                    cq7.w1(i);
                    if (cq7.J2(user)) {
                        pnVar.g(e19.d().e, z2);
                        pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
                    }
                }
                pnVar.g(null, z2);
                pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
            } else {
                pnVar.j(im3.f(chat.emoji_status), z2);
                pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
            }
        } else {
            pnVar.g(null, z2);
            pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
        }
        long c = user != null ? im3.c(user) : chat != null ? im3.c(chat) : 0L;
        pn pnVar2 = this.w0;
        if (c == 0 || this.O) {
            pnVar2.g(null, z2);
        } else {
            pnVar2.j(c, z2);
        }
        pnVar2.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
    }
}

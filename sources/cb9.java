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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cb9 extends ch0 implements r18, c6c {
    public y2c A0;
    public Paint B0;
    public final v61 C0;
    public final RectF D0;
    public final ck2 E0;
    public boolean F0;
    public yvc G0;
    public TLRPC.Chat H;
    public rvc H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public dz2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final v61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public y2c P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public p09 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public ed1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public nn8 f;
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
    public final hn q0;
    public final ld0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final f6c w;
    public final pm w0;
    public TLRPC.TL_sponsoredPeer x;
    public final pm x0;
    public TLRPC.User y;
    public final job y0;
    public final RectF z0;

    public cb9(Context context, f6c f6cVar) {
        super(context);
        this.Q = ztc.w0;
        this.i0 = cm.M(19.0f);
        this.q0 = new hn(this, 0L, 350L, i83.h);
        this.y0 = new job(null, false);
        this.z0 = new RectF();
        this.C0 = new v61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new v61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = m7c.b;
        this.w = f6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.p0(cm.M(23.0f));
        this.r = new ld0((f6c) null);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.E0 = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var);
        pm pmVar = new pm(cm.M(20.0f), this);
        this.w0 = pmVar;
        pmVar.setCallback(this);
        pm pmVar2 = new pm(cm.M(20.0f), this);
        this.x0 = pmVar2;
        pmVar2.setCallback(this);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.j6));
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            invalidate();
            return;
        }
        if (i == v18.l3) {
            TLRPC.User user = this.y;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.Q;
            if (user == null) {
                TLRPC.Chat chat = this.H;
                if (chat == null) {
                    dz2 dz2Var = this.J;
                    if (dz2Var == null) {
                        return;
                    }
                    if (this.p0 && dz2Var.m != null) {
                        requirementToContact = ep7.s1(i3).P2(this.J.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.p0) {
                requirementToContact = ep7.s1(i3).P2(this.y.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.r0 == z && this.s0 == gl3.j(requirementToContact)) {
                return;
            }
            this.r0 = z;
            this.s0 = gl3.j(requirementToContact);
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
        v18.e().b(this, v18.n4);
        if (this.p0) {
            v18.e().b(this, v18.l3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        v18.e().n(this, v18.n4);
        if (this.p0) {
            v18.e().n(this, v18.l3);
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
        p09 p09Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        f6c f6cVar = this.w;
        if (z) {
            Paint c = (!this.I0 || f6cVar == null) ? null : f6cVar.c("paintDivider");
            if (c == null) {
                c = j6c.h0;
            }
            Paint paint = c;
            if (on6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - cm.M(cm.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(cm.M(cm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.U) {
            ch0.r(this.V, this.W, j6c.X0);
            j6c.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = on6.a0;
            pm pmVar = this.w0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.R + cm.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.R - cm.M(3.0f)) - pmVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cm.M(3.0f)) - pmVar.s);
                ch0.s(pmVar, ceil, ((this.T.getHeight() - pmVar.s) / 2.0f) + this.S);
                pmVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.R, this.S);
                this.T.draw(canvas2);
                canvas2.restore();
                boolean z3 = on6.a0;
                pm pmVar2 = this.x0;
                ch0.s(pmVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - cm.M(3.0f)) - pmVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cm.M(3.0f)) - pmVar2.s) : (int) (this.T.getLineRight(0) + this.R + cm.M(f)), ((this.T.getHeight() - pmVar2.s) / 2.0f) + this.S);
                pmVar2.draw(canvas2);
                if (this.o0) {
                    oaa oaaVar = j6c.f1;
                    int M = on6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - cm.M(f)) - oaaVar.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cm.M(f)) - oaaVar.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + cm.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    oaaVar.getClass();
                    ch0.s(oaaVar, M, ((height - cm.M(16.0f)) / 2.0f) + f6);
                    oaaVar.draw(canvas2);
                }
            }
            f = 6.0f;
            ch0.s(pmVar, ceil, ((this.T.getHeight() - pmVar.s) / 2.0f) + this.S);
            pmVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = on6.a0;
            pm pmVar22 = this.x0;
            ch0.s(pmVar22, !z32 ? this.T.getLineLeft(0) == 0.0f ? (this.R - cm.M(3.0f)) - pmVar22.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - cm.M(3.0f)) - pmVar22.s) : (int) (this.T.getLineRight(0) + this.R + cm.M(f)), ((this.T.getHeight() - pmVar22.s) / 2.0f) + this.S);
            pmVar22.draw(canvas2);
            if (this.o0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.A0 == null || this.B0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = j6c.u0(j6c.xi, f6cVar);
            this.B0.setColor(j6c.p1(0.1f, u0));
            int M2 = cm.M(12.66f) + ((int) this.A0.j());
            int M3 = cm.M(17.33f);
            float M4 = on6.a0 ? cm.M(12.0f) : ny6.y(12.0f, getWidth(), M2);
            int i = this.S;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.z0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-cm.M(f), -cm.M(f));
            canvas2.save();
            float a = this.C0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.S);
            RectF rectF2 = cm.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.B0);
            this.A0.c(cm.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.v0 != null) {
            canvas2.save();
            canvas2.translate(this.u0 + this.e0, cm.M(this.Q0 ? 35.0f : 33.0f) + this.f0);
            this.v0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.l0;
        int i2 = this.i0;
        if (staticLayout2 != null) {
            int M5 = this.j0 - cm.M(5.5f);
            float M6 = cm.M(11.0f) + M5 + this.k0;
            float M7 = cm.M(23.0f) + i2;
            RectF rectF3 = this.D0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = cm.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, ep7.s1(this.Q).p2(this.K, 0L, null) ? j6c.v0 : j6c.t0);
            canvas2.save();
            canvas2.translate(this.j0, cm.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            ed1 ed1Var = this.b0;
            int v0 = j6c.v0(null, j6c.O8, false);
            int v02 = j6c.v0(null, j6c.Q8, false);
            ed1Var.g.setColor(v0);
            w2a w2aVar = ed1Var.e;
            if (w2aVar != null) {
                j6c.F1(w2aVar, v02, true);
            }
            RectF rectF4 = cm.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, cm.M(f4) + i2);
            rectF4.inset(-cm.M(f2), -cm.M(f5));
            ed1 ed1Var2 = this.b0;
            ed1Var2.i = false;
            ed1Var2.c = 0;
            ed1Var2.a(rectF4);
            ed1 ed1Var3 = this.b0;
            ed1Var3.n = true;
            ed1Var3.c(canvas2, ed1Var3.g);
            w2a w2aVar2 = ed1Var3.e;
            if (w2aVar2 != null) {
                w2aVar2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, cm.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            TLRPC.Chat chat = this.H;
            job jobVar = this.y0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.y;
                if (user != null) {
                    mob.h(user.id, canvas2, imageReceiver, jobVar);
                } else if (chat != null) {
                    if (dg2.Y(chat)) {
                        Drawable drawable = j6c.P0;
                        RectF rectF5 = jobVar.F;
                        RectF rectF6 = jobVar.F;
                        rw3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    mob.h(-this.H.id, canvas2, imageReceiver, jobVar);
                } else {
                    imageReceiver.j0(jobVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                nn8 nn8Var = this.f;
                if (nn8Var == null) {
                    nn8Var = new nn8();
                    this.f = nn8Var;
                }
                RectF rectF7 = jobVar.F;
                RectF rectF8 = jobVar.F;
                nn8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.j0(rectF8);
                imageReceiver.g(canvas2);
                canvas2.restore();
            }
        }
        float d = this.q0.d(this.r0);
        if (d > 0.0f) {
            float r = imageReceiver.r() + cm.M(14.0f);
            float q = imageReceiver.q() + cm.M(f2);
            canvas2.save();
            j6c.q0.setColor(j6c.u0(j6c.X5, f6cVar));
            canvas2.drawCircle(q, r, cm.M(11.33f) * d, j6c.q0);
            p09 p09Var2 = this.S0;
            if (p09Var2 == null) {
                p09Var = new p09(j6c.uk, j6c.vk, -1, -1, this.w);
                this.S0 = p09Var;
            } else {
                p09Var = p09Var2;
            }
            p09Var.d((int) (q - cm.M(10.0f)), 0.0f, (int) (r - cm.M(10.0f)), (int) (cm.M(10.0f) + q), 0.0f, (int) (cm.M(10.0f) + r));
            canvas2.drawCircle(q, r, cm.M(10.0f) * d, this.S0.f);
            if (this.T0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.T0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.T0.setBounds((int) (q - (((r6.getIntrinsicWidth() / f3) * 0.875f) * d)), (int) (r - (((this.T0.getIntrinsicHeight() / f3) * 0.875f) * d)), (int) (((this.T0.getIntrinsicWidth() / f3) * 0.875f * d) + q), (int) (((this.T0.getIntrinsicHeight() / f3) * 0.875f * d) + r));
            this.T0.setAlpha((int) (d * 255.0f));
            this.T0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.t0 || this.P0 == null) {
            return;
        }
        float M8 = cm.M(28.0f) + this.P0.c;
        float M9 = on6.a0 ? cm.M(15.0f) : (getWidth() - M8) - cm.M(15.0f);
        float M10 = cm.M(28.0f);
        int v03 = j6c.v0(null, j6c.xi, false);
        Paint paint2 = this.N0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.O0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.M0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.P0.c(M9 + cm.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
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
            sb.append(on6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ck2 ck2Var = this.E0;
        if (ck2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ck2Var.a.q);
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
        ck2 ck2Var = this.E0;
        if (ck2Var != null) {
            int M = on6.a0 ? (i3 - i) - cm.M(42.0f) : cm.M(42.0f);
            int M2 = cm.M(36.0f);
            ck2Var.layout(M, M2, ck2Var.getMeasuredWidth() + M, ck2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            v();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ck2 ck2Var = this.E0;
        if (ck2Var != null) {
            ck2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.Q0 ? cm.M(56.0f) : cm.M(60.0f) + (this.P ? 1 : 0));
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
        ed1 ed1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            v61 v61Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                v61Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (v61Var.i) {
                        this.G0.a(this.y);
                    }
                    v61Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    v61Var.c(false);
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
            v61 v61Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                v61Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (v61Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    v61Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    v61Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((ed1Var = this.b0) == null || !ed1Var.b(motionEvent))) {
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

    public void setOnSponsoredOptionsClick(rvc rvcVar) {
        this.H0 = rvcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        y2c y2cVar = this.P0;
        if (y2cVar == null) {
            y2cVar = new y2c(on6.M0(2131752998, null), 14.0f, cm.o());
            this.P0 = y2cVar;
        }
        if (z) {
            i = cm.M(30.0f) + ((int) y2cVar.c);
        } else {
            i = 0;
        }
        if (on6.a0) {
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
        y(0);
    }

    @Override // c6c
    public final void updateColors() {
        int i = this.U0;
        int i2 = m7c.b;
        if (i == i2) {
            if (this.T == null || getMeasuredWidth() <= 0) {
                return;
            }
            v();
            return;
        }
        this.U0 = i2;
        try {
            y(0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v() {
        TLRPC.Chat M0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        TLRPC.UserStatus userStatus;
        int i;
        int M;
        byte b = 0;
        this.U = false;
        this.n0 = false;
        this.o0 = false;
        TLRPC.EncryptedChat encryptedChat = this.I;
        int i2 = this.Q;
        if (encryptedChat != null) {
            this.U = true;
            this.K = gl3.E(encryptedChat.id);
            if (on6.a0) {
                this.V = (getMeasuredWidth() - cm.M(cm.C + 2)) - j6c.X0.getIntrinsicWidth();
                this.R = cm.M(11.0f);
            } else {
                this.V = cm.M(cm.C);
                this.R = j6c.X0.getIntrinsicWidth() + cm.M(r2 + 4);
            }
            this.W = cm.M(22.0f);
            z(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.H;
            if (chat != null) {
                this.K = -chat.id;
                this.n0 = chat.verified;
                if (chat.monoforum && (M0 = ep7.s1(i2).M0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = M0.verified;
                }
                if (on6.a0) {
                    this.R = cm.M(11.0f);
                } else {
                    this.R = cm.M(cm.C);
                }
                z(this.n0, null, this.H, false);
            } else {
                TLRPC.User user = this.y;
                if (user != null) {
                    this.K = user.id;
                    if (on6.a0) {
                        this.R = cm.M(11.0f);
                    } else {
                        this.R = cm.M(cm.C);
                    }
                    this.W = cm.M(21.0f);
                    TLRPC.User user2 = this.y;
                    boolean z = user2 != null && this.I == null && !this.O && ep7.s1(i2).r2(user2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        ep7.s1(i2);
                    }
                    z(this.n0, this.y, null, false);
                    if (this.o0) {
                        j6c.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (on6.a0) {
                        this.R = cm.M(11.0f);
                    } else {
                        this.R = cm.M(cm.C);
                    }
                    if (this.b0 == null) {
                        ed1 ed1Var = new ed1(this);
                        this.b0 = ed1Var;
                        ed1Var.h = new bb9(this, b);
                    }
                }
            }
        }
        if (on6.a0) {
            this.u0 = cm.M(11.0f);
        } else {
            this.u0 = cm.M(cm.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(on6.M0(2131745439, null)).append((CharSequence) " i");
                mq2 mq2Var = new mq2(R.drawable.ic_ab_other, 0);
                mq2Var.L = 0.55f;
                mq2Var.M = 0.55f;
                mq2Var.K = 0.7f;
                mq2Var.r = -cm.M(2.0f);
                mq2Var.s = 0.0f;
                append.setSpan(mq2Var, append.length() - 1, append.length(), 33);
                this.A0 = new y2c(append, 12.0f, null);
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
        f6c f6cVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat M02 = ep7.s1(i2).M0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (M02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.V(M02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) on6.M0(2131748022, null));
                    spannableStringBuilder.setSpan(new an4(on6.M0(2131748022, null), j6c.s6, f6cVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = cm.F2(cm.D2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = cm.F2(cm.D2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.y;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = cm.F2(cm.D2(muc.r(user3)));
            }
        }
        CharSequence M2 = cm.M2(charSequence4);
        if (TextUtils.isEmpty(M2)) {
            TLRPC.User user4 = this.y;
            M2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? on6.M0(2131749013, null) : cyb.i(new StringBuilder("+"), this.y.phone, om8.g());
        }
        if (this.I0) {
            if (this.J0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.J0 = textPaint2;
                textPaint2.setTypeface(cm.o());
            }
            this.J0.setTextSize(cm.M(this.Q0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.I;
            TextPaint textPaint3 = this.J0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(j6c.u0(j6c.T8, f6cVar));
            } else {
                textPaint3.setColor(j6c.u0(j6c.R8, f6cVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? j6c.B0 : j6c.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (on6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - cm.M(cm.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - cm.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= j6c.X0.getIntrinsicWidth() + cm.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M3 = cm.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M3;
            this.a0 = i3;
            if (on6.a0) {
                this.R += M3;
            }
        }
        if (this.J != null) {
            int measureText = (int) (j6c.I0.measureText(on6.M0(2131748859, null)) + 1.0f);
            this.c0 = new StaticLayout(on6.M0(2131748859, null), j6c.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (on6.a0) {
                this.d0 = cm.M(16.0f) + cm.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - cm.M(19.0f)) - cm.M(16.0f);
            }
            i3 = wz8.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int V0 = ep7.s1(i2).V0((TLRPC.Dialog) ep7.s1(i2).W.f(this.K));
            if (V0 != 0) {
                this.h0 = V0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(V0);
                this.k0 = Math.max(cm.M(12.0f), (int) Math.ceil(j6c.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, j6c.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M4 = cm.M(18.0f) + this.k0;
                this.a0 -= M4;
                paddingRight -= M4;
                if (on6.a0) {
                    this.j0 = cm.M(19.0f);
                    this.R += M4;
                    this.u0 += M4;
                } else {
                    this.j0 = (getMeasuredWidth() - this.k0) - cm.M(19.0f);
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
        pm pmVar = this.w0;
        boolean d = pmVar.d();
        int i5 = pmVar.s;
        if (!d) {
            if (on6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        pm pmVar2 = this.x0;
        if (!pmVar2.d() && !on6.a0) {
            this.a0 -= pmVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = j6c.f1.getIntrinsicWidth() + cm.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (on6.a0) {
                this.R += intrinsicWidth;
            }
        }
        int i6 = this.a0;
        if (i6 < 0) {
            this.a0 = 0;
            i6 = 0;
        }
        float M5 = i6 - cm.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(M2, textPaint4, M5, truncateAt);
        if (ellipsize != null) {
            ellipsize = m14.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = j6c.N0;
        TLRPC.Chat chat3 = this.H;
        if (chat3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                TLRPC.User user5 = this.y;
                if (user5 == null) {
                    charSequence = null;
                } else if (ep7.K2(user5)) {
                    charSequence = on6.M0(2131743845, null);
                } else {
                    TLRPC.User user6 = this.y;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? on6.H(' ', "BotUsersShort", i8) : on6.M0(2131753143, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = on6.M0(2131743138, null);
                        } else if (muc.C(j)) {
                            charSequence = on6.M0(2131745159, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = on6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = j6c.M0;
                            }
                            TLRPC.User user7 = this.y;
                            if (user7 != null && (user7.id == ztc.h(i2).e() || ((userStatus = this.y.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = j6c.M0;
                                charSequence = on6.M0(2131747432, null);
                            }
                        }
                    }
                }
            }
            if (this.O || muc.B(this.y)) {
                this.S = cm.M(20.0f);
                charSequence = null;
            }
        } else {
            if (dg2.Y(chat3)) {
                charSequence = on6.M0(2131751949, null).toLowerCase();
            } else {
                boolean V = dg2.V(this.H);
                TLRPC.Chat chat4 = this.H;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? on6.H(',', "Subscribers", i9) : !dg2.t0(chat4) ? on6.M0(2131752293, null).toLowerCase() : on6.M0(2131752282, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? on6.H(',', "Members", i10) : chat4.has_geo ? on6.M0(2131748324, null) : dg2.p0(chat4) ? on6.M0(2131748023, null) : !dg2.t0(this.H) ? on6.M0(2131748323, null).toLowerCase() : on6.M0(2131748320, null).toLowerCase();
                }
            }
            this.S = cm.M(19.0f);
        }
        if (this.I0) {
            TextPaint textPaint6 = this.K0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.K0 = textPaint6;
            }
            textPaint6.setTextSize(cm.M(this.Q0 ? 13.0f : 15.0f));
            if (textPaint5 == j6c.N0) {
                this.K0.setColor(j6c.u0(j6c.u6, f6cVar));
            } else if (textPaint5 == j6c.M0) {
                this.K0.setColor(j6c.u0(j6c.j6, f6cVar));
            }
            textPaint5 = this.K0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.S = cm.M(20.0f);
            this.v0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - cm.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.v0 = staticLayout;
            this.S = cm.M(9.0f);
            this.W -= cm.M(10.0f);
        }
        if (on6.a0) {
            M = (getMeasuredWidth() - cm.M(57.0f)) - getPaddingRight();
        } else {
            M = cm.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, cm.M(this.Q0 ? 6.0f : 7.0f), cm.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, cm.M(this.Q0 ? 44.0f : 46.0f) + cm.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = on6.a0;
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
            this.R = cm.M(1.0f) + this.R;
            this.S = cm.M(1.0f) + this.S;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w(boolean z, boolean z2) {
        ck2 ck2Var = this.E0;
        if (ck2Var == null) {
            return;
        }
        ck2Var.a(z, z2);
    }

    public final void x(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
            TL_account.RequirementToContact P2 = this.p0 ? ep7.s1(i).P2(this.y.id) : null;
            this.r0 = P2 instanceof TL_account.requirementToContactPremium;
            this.s0 = gl3.j(P2);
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
            this.s0 = gl3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof dz2) {
            dz2 dz2Var = (dz2) obj;
            this.J = dz2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && dz2Var.m != null) {
                requirementToContact = ep7.s1(i).P2(this.J.m.id);
            }
            this.r0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.s0 = gl3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        y(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(int i) {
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
        ld0 ld0Var = this.r;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            ld0Var.q(user2);
            if (muc.B(this.y)) {
                ld0Var.f(12);
                imageReceiver.c0(null, null, ld0Var, null, null, 0);
            } else if (this.O) {
                ld0Var.f(1);
                imageReceiver.c0(null, null, ld0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.Z(qy5.m(i3, 1, user3), "50_50", qy5.m(ztc.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = ld0Var;
                fileLocation = fileLocation3;
                imageReceiver.Z(qy5.m(i3, 1, user3), "50_50", qy5.m(ztc.w0, 2, this.y), "50_50", drawable2, this.y, 0);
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
                            ld0Var.p(chat);
                            imageReceiver.Z(qy5.m(i3, 1, this.H), "50_50", qy5.m(ztc.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            lw4.o(i3, chat, ld0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = ld0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                dz2 dz2Var = this.J;
                if (dz2Var != null) {
                    ld0Var.j(0L, dz2Var.i, dz2Var.j, null);
                    imageReceiver.c0(null, null, ld0Var, null, null, 0);
                } else {
                    ld0Var.j(0L, null, null, null);
                    imageReceiver.c0(null, null, ld0Var, null, null, 0);
                }
            }
        }
        if (dg2.Y(this.H)) {
            int M2 = cm.M(46.0f);
            Rect rect = rw3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.H;
            if (chat2 == null || !chat2.monoforum) {
                M = cm.M(this.R0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.p0(M);
        if (i != 0) {
            int i4 = ep7.z5;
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
                z(z, user4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    TLRPC.Chat chat4 = this.H;
                    i2 = chat4.monoforum ? lw4.i(i3, chat4, false) : chat4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) ep7.s1(i3).W.f(this.K)) == null || ep7.s1(i3).V0(dialog) == this.h0) ? z2 : true)) {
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
                this.L = chat5.monoforum ? lw4.i(i3, chat5, false) : chat5.title;
            }
        }
        this.N = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            v();
        }
        postInvalidate();
    }

    public final void z(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = on6.a0;
        pm pmVar = this.x0;
        pmVar.a = z3;
        int i = this.Q;
        f6c f6cVar = this.w;
        if (user == null || this.I != null || this.O || !ep7.s1(i).r2(user.id)) {
            if (this.L0) {
                if (z) {
                    pmVar.g(new pq2(j6c.c1, j6c.g1, 0, 0), z2);
                    pmVar.k(null);
                } else if (user != null && !this.O && gl3.f(user.emoji_status) != 0) {
                    pmVar.j(gl3.f(user.emoji_status), z2);
                    pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
                }
            }
            if (!this.L0 || chat == null || this.O || gl3.f(chat.emoji_status) == 0) {
                if (this.L0 && user != null && !this.O) {
                    ep7.s1(i);
                    if (ep7.F2(user)) {
                        pmVar.g(q09.d().e, z2);
                        pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
                    }
                }
                pmVar.g(null, z2);
                pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
            } else {
                pmVar.j(gl3.f(chat.emoji_status), z2);
                pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
            }
        } else {
            pmVar.g(null, z2);
            pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
        }
        long c = user != null ? gl3.c(user) : chat != null ? gl3.c(chat) : 0L;
        pm pmVar2 = this.w0;
        if (c == 0 || this.O) {
            pmVar2.g(null, z2);
        } else {
            pmVar2.j(c, z2);
        }
        pmVar2.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
    }
}

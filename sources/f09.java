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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f09 extends bh0 implements ss7, tue {
    public ore A0;
    public Paint B0;
    public final a61 C0;
    public final RectF D0;
    public final xg2 E0;
    public boolean F0;
    public yjf G0;
    public iqb H;
    public rjf H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public rv2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final a61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public ore P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public jq8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public bc1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public jd8 f;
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
    public final un q0;
    public final nd0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final wue w;
    public final cn w0;
    public ewc x;
    public final cn x0;
    public s8d y;
    public final f9b y0;
    public final RectF z0;

    public f09(Context context, wue wueVar) {
        super(context);
        this.Q = zhf.w0;
        this.i0 = pm.M(19.0f);
        this.q0 = new un(this, 0L, 350L, t43.h);
        this.y0 = new f9b(null, false);
        this.z0 = new RectF();
        this.C0 = new a61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new a61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = bwe.b;
        this.w = wueVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(pm.M(23.0f));
        this.r = new nd0((wue) null);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.E0 = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var);
        cn cnVar = new cn(pm.M(20.0f), this);
        this.w0 = cnVar;
        cnVar.setCallback(this);
        cn cnVar2 = new cn(pm.M(20.0f), this);
        this.x0 = cnVar2;
        cnVar2.setCallback(this);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.j6));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            invalidate();
            return;
        }
        if (i == ws7.o3) {
            s8d s8dVar = this.y;
            nrc nrcVar = null;
            nrcVar = null;
            nrcVar = null;
            nrcVar = null;
            int i3 = this.Q;
            if (s8dVar == null) {
                iqb iqbVar = this.H;
                if (iqbVar == null) {
                    rv2 rv2Var = this.J;
                    if (rv2Var == null) {
                        return;
                    }
                    if (this.p0 && rv2Var.m != null) {
                        nrcVar = gg7.w1(i3).R2(this.J.m.id);
                    }
                } else if (iqbVar.send_paid_messages_stars != 0) {
                    prc prcVar = new prc();
                    prcVar.stars_amount = iqbVar.send_paid_messages_stars;
                    nrcVar = prcVar;
                }
            } else if (this.p0) {
                nrcVar = gg7.w1(i3).R2(this.y.id);
            }
            boolean z = nrcVar instanceof qrc;
            if (this.r0 == z && this.s0 == nth.j(nrcVar)) {
                return;
            }
            this.r0 = z;
            this.s0 = nth.j(nrcVar);
            invalidate();
        }
    }

    public iqb getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public s8d getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        ws7.e().b(this, ws7.r4);
        if (this.p0) {
            ws7.e().b(this, ws7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        ws7.e().n(this, ws7.r4);
        if (this.p0) {
            ws7.e().n(this, ws7.o3);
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
        jq8 jq8Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        wue wueVar = this.w;
        if (z) {
            Paint c = (!this.I0 || wueVar == null) ? null : wueVar.c("paintDivider");
            if (c == null) {
                c = ave.h0;
            }
            Paint paint = c;
            if (rf6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(pm.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(pm.M(pm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.U) {
            bh0.q(this.V, this.W, ave.X0);
            ave.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = rf6.a0;
            cn cnVar = this.w0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.R + pm.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.R - pm.M(3.0f)) - cnVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(3.0f)) - cnVar.s);
                bh0.r(cnVar, ceil, ((this.T.getHeight() - cnVar.s) / 2.0f) + this.S);
                cnVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.R, this.S);
                this.T.draw(canvas2);
                canvas2.restore();
                boolean z3 = rf6.a0;
                cn cnVar2 = this.x0;
                bh0.r(cnVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - pm.M(3.0f)) - cnVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(3.0f)) - cnVar2.s) : (int) (this.T.getLineRight(0) + this.R + pm.M(f)), ((this.T.getHeight() - cnVar2.s) / 2.0f) + this.S);
                cnVar2.draw(canvas2);
                if (this.o0) {
                    by9 by9Var = ave.f1;
                    int M = rf6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - pm.M(f)) - by9Var.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(f)) - by9Var.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + pm.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    by9Var.getClass();
                    bh0.r(by9Var, M, ((height - pm.M(16.0f)) / 2.0f) + f6);
                    by9Var.draw(canvas2);
                }
            }
            f = 6.0f;
            bh0.r(cnVar, ceil, ((this.T.getHeight() - cnVar.s) / 2.0f) + this.S);
            cnVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = rf6.a0;
            cn cnVar22 = this.x0;
            bh0.r(cnVar22, !z32 ? this.T.getLineLeft(0) == 0.0f ? (this.R - pm.M(3.0f)) - cnVar22.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(3.0f)) - cnVar22.s) : (int) (this.T.getLineRight(0) + this.R + pm.M(f)), ((this.T.getHeight() - cnVar22.s) / 2.0f) + this.S);
            cnVar22.draw(canvas2);
            if (this.o0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.A0 == null || this.B0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = ave.u0(ave.xi, wueVar);
            this.B0.setColor(ave.q1(0.1f, u0));
            int M2 = pm.M(12.66f) + ((int) this.A0.j());
            int M3 = pm.M(17.33f);
            float M4 = rf6.a0 ? pm.M(12.0f) : zo6.A(12.0f, getWidth(), M2);
            int i = this.S;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.z0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-pm.M(f), -pm.M(f));
            canvas2.save();
            float a = this.C0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.S);
            RectF rectF2 = pm.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.B0);
            this.A0.c(pm.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.v0 != null) {
            canvas2.save();
            canvas2.translate(this.u0 + this.e0, pm.M(this.Q0 ? 35.0f : 33.0f) + this.f0);
            this.v0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.l0;
        int i2 = this.i0;
        if (staticLayout2 != null) {
            int M5 = this.j0 - pm.M(5.5f);
            float M6 = pm.M(11.0f) + M5 + this.k0;
            float M7 = pm.M(23.0f) + i2;
            RectF rectF3 = this.D0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = pm.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, gg7.w1(this.Q).t2(this.K, 0L, null) ? ave.v0 : ave.t0);
            canvas2.save();
            canvas2.translate(this.j0, pm.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            bc1 bc1Var = this.b0;
            int v0 = ave.v0(null, ave.O8, false);
            int v02 = ave.v0(null, ave.Q8, false);
            bc1Var.g.setColor(v0);
            rq9 rq9Var = bc1Var.e;
            if (rq9Var != null) {
                ave.G1(rq9Var, v02, true);
            }
            RectF rectF4 = pm.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, pm.M(f4) + i2);
            rectF4.inset(-pm.M(f2), -pm.M(f5));
            bc1 bc1Var2 = this.b0;
            bc1Var2.i = false;
            bc1Var2.c = 0;
            bc1Var2.a(rectF4);
            bc1 bc1Var3 = this.b0;
            bc1Var3.n = true;
            bc1Var3.c(canvas2, bc1Var3.g);
            rq9 rq9Var2 = bc1Var3.e;
            if (rq9Var2 != null) {
                rq9Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, pm.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            iqb iqbVar = this.H;
            f9b f9bVar = this.y0;
            if (iqbVar == null || !iqbVar.monoforum) {
                s8d s8dVar = this.y;
                if (s8dVar != null) {
                    h9b.h(s8dVar.id, canvas2, imageReceiver, f9bVar);
                } else if (iqbVar != null) {
                    if (gd2.Y(iqbVar)) {
                        Drawable drawable = ave.P0;
                        RectF rectF5 = f9bVar.F;
                        RectF rectF6 = f9bVar.F;
                        ct3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    h9b.h(-this.H.id, canvas2, imageReceiver, f9bVar);
                } else {
                    imageReceiver.i0(f9bVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                jd8 jd8Var = this.f;
                if (jd8Var == null) {
                    jd8Var = new jd8();
                    this.f = jd8Var;
                }
                RectF rectF7 = f9bVar.F;
                RectF rectF8 = f9bVar.F;
                jd8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.i0(rectF8);
                imageReceiver.g(canvas2);
                canvas2.restore();
            }
        }
        float e = this.q0.e(this.r0);
        if (e > 0.0f) {
            float r = imageReceiver.r() + pm.M(14.0f);
            float q = imageReceiver.q() + pm.M(f2);
            canvas2.save();
            ave.q0.setColor(ave.u0(ave.X5, wueVar));
            canvas2.drawCircle(q, r, pm.M(11.33f) * e, ave.q0);
            jq8 jq8Var2 = this.S0;
            if (jq8Var2 == null) {
                jq8Var = new jq8(ave.uk, ave.vk, -1, -1, this.w);
                this.S0 = jq8Var;
            } else {
                jq8Var = jq8Var2;
            }
            jq8Var.d((int) (q - pm.M(10.0f)), 0.0f, (int) (r - pm.M(10.0f)), (int) (pm.M(10.0f) + q), 0.0f, (int) (pm.M(10.0f) + r));
            canvas2.drawCircle(q, r, pm.M(10.0f) * e, this.S0.f);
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
        float M8 = pm.M(28.0f) + this.P0.c;
        float M9 = rf6.a0 ? pm.M(15.0f) : (getWidth() - M8) - pm.M(15.0f);
        float M10 = pm.M(28.0f);
        int v03 = ave.v0(null, ave.xi, false);
        Paint paint2 = this.N0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.O0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.M0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.P0.c(M9 + pm.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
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
            sb.append(rf6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        xg2 xg2Var = this.E0;
        if (xg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(xg2Var.a.q);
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
        xg2 xg2Var = this.E0;
        if (xg2Var != null) {
            int M = rf6.a0 ? (i3 - i) - pm.M(42.0f) : pm.M(42.0f);
            int M2 = pm.M(36.0f);
            xg2Var.layout(M, M2, xg2Var.getMeasuredWidth() + M, xg2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            t();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        xg2 xg2Var = this.E0;
        if (xg2Var != null) {
            xg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.Q0 ? pm.M(56.0f) : pm.M(60.0f) + (this.P ? 1 : 0));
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
        bc1 bc1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            a61 a61Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                a61Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (a61Var.i) {
                        this.G0.a(this.y);
                    }
                    a61Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    a61Var.c(false);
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
            a61 a61Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                a61Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (a61Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    a61Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    a61Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((bc1Var = this.b0) == null || !bc1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(ewc ewcVar) {
        this.x = ewcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(rjf rjfVar) {
        this.H0 = rjfVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        ore oreVar = this.P0;
        if (oreVar == null) {
            oreVar = new ore(rf6.M0(2131752966, null), 14.0f, pm.o());
            this.P0 = oreVar;
        }
        if (z) {
            i = pm.M(30.0f) + ((int) oreVar.c);
        } else {
            i = 0;
        }
        if (rf6.a0) {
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
        w(0);
    }

    public final void t() {
        iqb O0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        t9d t9dVar;
        int i;
        int M;
        this.U = false;
        this.n0 = false;
        this.o0 = false;
        TLRPC.EncryptedChat encryptedChat = this.I;
        int i2 = this.Q;
        if (encryptedChat != null) {
            this.U = true;
            this.K = nth.E(encryptedChat.id);
            if (rf6.a0) {
                this.V = (getMeasuredWidth() - pm.M(pm.C + 2)) - ave.X0.getIntrinsicWidth();
                this.R = pm.M(11.0f);
            } else {
                this.V = pm.M(pm.C);
                this.R = ave.X0.getIntrinsicWidth() + pm.M(r2 + 4);
            }
            this.W = pm.M(22.0f);
            x(false, null, null, false);
        } else {
            iqb iqbVar = this.H;
            if (iqbVar != null) {
                this.K = -iqbVar.id;
                this.n0 = iqbVar.verified;
                if (iqbVar.monoforum && (O0 = gg7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = O0.verified;
                }
                if (rf6.a0) {
                    this.R = pm.M(11.0f);
                } else {
                    this.R = pm.M(pm.C);
                }
                x(this.n0, null, this.H, false);
            } else {
                s8d s8dVar = this.y;
                if (s8dVar != null) {
                    this.K = s8dVar.id;
                    if (rf6.a0) {
                        this.R = pm.M(11.0f);
                    } else {
                        this.R = pm.M(pm.C);
                    }
                    this.W = pm.M(21.0f);
                    s8d s8dVar2 = this.y;
                    boolean z = s8dVar2 != null && this.I == null && !this.O && gg7.w1(i2).v2(s8dVar2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        gg7.w1(i2);
                    }
                    x(this.n0, this.y, null, false);
                    if (this.o0) {
                        ave.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (rf6.a0) {
                        this.R = pm.M(11.0f);
                    } else {
                        this.R = pm.M(pm.C);
                    }
                    if (this.b0 == null) {
                        bc1 bc1Var = new bc1(this);
                        this.b0 = bc1Var;
                        bc1Var.h = new nv8(this, (byte) 7);
                    }
                }
            }
        }
        if (rf6.a0) {
            this.u0 = pm.M(11.0f);
        } else {
            this.u0 = pm.M(pm.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(rf6.M0(2131745364, null)).append((CharSequence) " i");
                fn2 fn2Var = new fn2(R.drawable.ic_ab_other, 0);
                fn2Var.L = 0.55f;
                fn2Var.M = 0.55f;
                fn2Var.K = 0.7f;
                fn2Var.r = -pm.M(2.0f);
                fn2Var.s = 0.0f;
                append.setSpan(fn2Var, append.length() - 1, append.length(), 33);
                this.A0 = new ore(append, 12.0f, null);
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
        iqb iqbVar2 = this.H;
        wue wueVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (iqbVar2 != null) {
            charSequence4 = charSequence3;
            if (iqbVar2.monoforum) {
                iqb O02 = gg7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (O02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.V(O02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131747948, null));
                    spannableStringBuilder.setSpan(new xh4(rf6.M0(2131747948, null), ave.s6, wueVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = pm.G2(pm.E2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = pm.G2(pm.E2(iqbVar2.title));
            }
        } else if (charSequence3 == null) {
            s8d s8dVar3 = this.y;
            charSequence4 = charSequence3;
            if (s8dVar3 != null) {
                charSequence4 = pm.G2(pm.E2(iif.r(s8dVar3)));
            }
        }
        CharSequence O2 = pm.O2(charSequence4);
        if (TextUtils.isEmpty(O2)) {
            s8d s8dVar4 = this.y;
            O2 = (s8dVar4 == null || TextUtils.isEmpty(s8dVar4.phone)) ? rf6.M0(2131748970, null) : loa.m(new StringBuilder("+"), this.y.phone, oc8.g());
        }
        if (this.I0) {
            if (this.J0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.J0 = textPaint2;
                textPaint2.setTypeface(pm.o());
            }
            this.J0.setTextSize(pm.M(this.Q0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.I;
            TextPaint textPaint3 = this.J0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(ave.u0(ave.T8, wueVar));
            } else {
                textPaint3.setColor(ave.u0(ave.R8, wueVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? ave.B0 : ave.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (rf6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - pm.M(pm.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - pm.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= ave.X0.getIntrinsicWidth() + pm.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M2 = pm.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M2;
            this.a0 = i3;
            if (rf6.a0) {
                this.R += M2;
            }
        }
        if (this.J != null) {
            int measureText = (int) (ave.I0.measureText(rf6.M0(2131748816, null)) + 1.0f);
            this.c0 = new StaticLayout(rf6.M0(2131748816, null), ave.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (rf6.a0) {
                this.d0 = pm.M(16.0f) + pm.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - pm.M(19.0f)) - pm.M(16.0f);
            }
            i3 = qp8.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int X0 = gg7.w1(i2).X0((qub) gg7.w1(i2).W.f(this.K));
            if (X0 != 0) {
                this.h0 = X0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(X0);
                this.k0 = Math.max(pm.M(12.0f), (int) Math.ceil(ave.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, ave.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = pm.M(18.0f) + this.k0;
                this.a0 -= M3;
                paddingRight -= M3;
                if (rf6.a0) {
                    this.j0 = pm.M(19.0f);
                    this.R += M3;
                    this.u0 += M3;
                } else {
                    this.j0 = (getMeasuredWidth() - this.k0) - pm.M(19.0f);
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
        cn cnVar = this.w0;
        boolean d = cnVar.d();
        int i5 = cnVar.s;
        if (!d) {
            if (rf6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        cn cnVar2 = this.x0;
        if (!cnVar2.d() && !rf6.a0) {
            this.a0 -= cnVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = ave.f1.getIntrinsicWidth() + pm.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (rf6.a0) {
                this.R += intrinsicWidth;
            }
        }
        int i6 = this.a0;
        if (i6 < 0) {
            this.a0 = 0;
            i6 = 0;
        }
        float M4 = i6 - pm.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(O2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = wx3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = ave.N0;
        iqb iqbVar3 = this.H;
        if (iqbVar3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                s8d s8dVar5 = this.y;
                if (s8dVar5 == null) {
                    charSequence = null;
                } else if (gg7.O2(s8dVar5)) {
                    charSequence = rf6.M0(2131743738, null);
                } else {
                    s8d s8dVar6 = this.y;
                    if (s8dVar6.bot) {
                        int i8 = s8dVar6.bot_active_users;
                        charSequence = i8 != 0 ? rf6.H(' ', "BotUsersShort", i8) : rf6.M0(2131753111, null);
                    } else {
                        long j = s8dVar6.id;
                        if (j == 489000) {
                            charSequence = rf6.M0(2131743029, null);
                        } else if (iif.C(j)) {
                            charSequence = rf6.M0(2131745084, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = rf6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = ave.M0;
                            }
                            s8d s8dVar7 = this.y;
                            if (s8dVar7 != null && (s8dVar7.id == zhf.h(i2).e() || ((t9dVar = this.y.status) != null && t9dVar.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = ave.M0;
                                charSequence = rf6.M0(2131747358, null);
                            }
                        }
                    }
                }
            }
            if (this.O || iif.B(this.y)) {
                this.S = pm.M(20.0f);
                charSequence = null;
            }
        } else {
            if (gd2.Y(iqbVar3)) {
                charSequence = rf6.M0(2131751913, null).toLowerCase();
            } else {
                boolean V = gd2.V(this.H);
                iqb iqbVar4 = this.H;
                if (V) {
                    int i9 = iqbVar4.participants_count;
                    charSequence = i9 != 0 ? rf6.H(',', "Subscribers", i9) : !gd2.t0(iqbVar4) ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131752247, null).toLowerCase();
                } else {
                    int i10 = iqbVar4.participants_count;
                    charSequence = i10 != 0 ? rf6.H(',', "Members", i10) : iqbVar4.has_geo ? rf6.M0(2131748248, null) : gd2.p0(iqbVar4) ? rf6.M0(2131747949, null) : !gd2.t0(this.H) ? rf6.M0(2131748247, null).toLowerCase() : rf6.M0(2131748244, null).toLowerCase();
                }
            }
            this.S = pm.M(19.0f);
        }
        if (this.I0) {
            TextPaint textPaint6 = this.K0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.K0 = textPaint6;
            }
            textPaint6.setTextSize(pm.M(this.Q0 ? 13.0f : 15.0f));
            if (textPaint5 == ave.N0) {
                this.K0.setColor(ave.u0(ave.u6, wueVar));
            } else if (textPaint5 == ave.M0) {
                this.K0.setColor(ave.u0(ave.j6, wueVar));
            }
            textPaint5 = this.K0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.S = pm.M(20.0f);
            this.v0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - pm.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.v0 = staticLayout;
            this.S = pm.M(9.0f);
            this.W -= pm.M(10.0f);
        }
        if (rf6.a0) {
            M = (getMeasuredWidth() - pm.M(57.0f)) - getPaddingRight();
        } else {
            M = pm.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, pm.M(this.Q0 ? 6.0f : 7.0f), pm.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, pm.M(this.Q0 ? 44.0f : 46.0f) + pm.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = rf6.a0;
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
            this.R = pm.M(1.0f) + this.R;
            this.S = pm.M(1.0f) + this.S;
        }
    }

    public final void u(boolean z, boolean z2) {
        xg2 xg2Var = this.E0;
        if (xg2Var == null) {
            return;
        }
        xg2Var.a(z, z2);
    }

    @Override // tue
    public final void updateColors() {
        int i = this.U0;
        int i2 = bwe.b;
        if (i == i2) {
            if (this.T == null || getMeasuredWidth() <= 0) {
                return;
            }
            t();
            return;
        }
        this.U0 = i2;
        try {
            w(0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof s8d;
        int i = this.Q;
        nrc nrcVar = null;
        prc prcVar = null;
        nrcVar = null;
        if (z3) {
            this.y = (s8d) obj;
            this.H = null;
            this.J = null;
            nrc R2 = this.p0 ? gg7.w1(i).R2(this.y.id) : null;
            this.r0 = R2 instanceof qrc;
            this.s0 = nth.j(R2);
            setOpenBotButton(this.F0 && this.y.bot_has_main_app);
        } else if (obj instanceof iqb) {
            iqb iqbVar = (iqb) obj;
            this.H = iqbVar;
            this.y = null;
            this.J = null;
            if (iqbVar.send_paid_messages_stars != 0) {
                prcVar = new prc();
                prcVar.stars_amount = iqbVar.send_paid_messages_stars;
            }
            this.r0 = false;
            this.s0 = nth.j(prcVar);
            setOpenBotButton(false);
        } else if (obj instanceof rv2) {
            rv2 rv2Var = (rv2) obj;
            this.J = rv2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && rv2Var.m != null) {
                nrcVar = gg7.w1(i).R2(this.J.m.id);
            }
            this.r0 = nrcVar instanceof qrc;
            this.s0 = nth.j(nrcVar);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        w(0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i) {
        Drawable drawable;
        int M;
        qub qubVar;
        String i2;
        boolean z;
        s8d s8dVar;
        TLRPC.FileLocation fileLocation;
        Drawable drawable2;
        s8d s8dVar2 = this.y;
        ImageReceiver imageReceiver = this.n;
        nd0 nd0Var = this.r;
        int i3 = this.Q;
        TLRPC.FileLocation fileLocation2 = null;
        if (s8dVar2 != null) {
            nd0Var.p(s8dVar2);
            if (iif.B(this.y)) {
                nd0Var.f(12);
                imageReceiver.b0(null, null, nd0Var, null, null, 0);
            } else if (this.O) {
                nd0Var.f(1);
                imageReceiver.b0(null, null, nd0Var, null, null, 0);
            } else {
                s8d s8dVar3 = this.y;
                q9d q9dVar = s8dVar3.photo;
                if (q9dVar != null) {
                    fileLocation2 = q9dVar.photo_small;
                    Drawable drawable3 = q9dVar.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        imageReceiver.Y(tq5.m(i3, 1, s8dVar3), "50_50", tq5.m(zhf.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                    }
                }
                drawable2 = nd0Var;
                imageReceiver.Y(tq5.m(i3, 1, s8dVar3), "50_50", tq5.m(zhf.w0, 2, this.y), "50_50", drawable2, this.y, 0);
            }
        } else {
            iqb iqbVar = this.H;
            if (iqbVar != null) {
                wsb wsbVar = iqbVar.photo;
                if (wsbVar != null) {
                    fileLocation2 = wsbVar.photo_small;
                    Drawable drawable4 = wsbVar.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        if (iqbVar.monoforum) {
                            nd0Var.o(iqbVar);
                            imageReceiver.Y(tq5.m(i3, 1, this.H), "50_50", tq5.m(zhf.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            xq4.o(i3, iqbVar, nd0Var, imageReceiver);
                        }
                    }
                }
                drawable = nd0Var;
                if (iqbVar.monoforum) {
                }
            } else {
                rv2 rv2Var = this.J;
                if (rv2Var != null) {
                    nd0Var.j(0L, rv2Var.i, rv2Var.j, null);
                    imageReceiver.b0(null, null, nd0Var, null, null, 0);
                } else {
                    nd0Var.j(0L, null, null, null);
                    imageReceiver.b0(null, null, nd0Var, null, null, 0);
                }
            }
        }
        if (gd2.Y(this.H)) {
            int M2 = pm.M(46.0f);
            Rect rect = ct3.a;
            M = (M2 * 20) / 72;
        } else {
            iqb iqbVar2 = this.H;
            if (iqbVar2 == null || !iqbVar2.monoforum) {
                M = pm.M(this.R0 ? 10.0f : (iqbVar2 == null || !iqbVar2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.o0(M);
        if (i != 0) {
            int i4 = gg7.A5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.H == null)) && ((fileLocation = this.N) == null ? fileLocation2 != null : !(fileLocation2 != null && fileLocation.volume_id == fileLocation2.volume_id && fileLocation.local_id == fileLocation2.local_id));
            if (!z2 && (i & 4) != 0 && (s8dVar = this.y) != null) {
                t9d t9dVar = s8dVar.status;
                if ((t9dVar != null ? t9dVar.expires : 0) != this.M) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                s8d s8dVar4 = this.y;
                if (s8dVar4 == null) {
                    iqb iqbVar3 = this.H;
                    if (iqbVar3 != null) {
                        z = iqbVar3.verified;
                    }
                } else {
                    z = s8dVar4.verified;
                }
                x(z, s8dVar4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    iqb iqbVar4 = this.H;
                    i2 = iqbVar4.monoforum ? xq4.i(i3, iqbVar4, false) : iqbVar4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (qubVar = (qub) gg7.w1(i3).W.f(this.K)) == null || gg7.w1(i3).X0(qubVar) == this.h0) ? z2 : true)) {
                return;
            }
        }
        s8d s8dVar5 = this.y;
        if (s8dVar5 != null) {
            t9d t9dVar2 = s8dVar5.status;
            if (t9dVar2 != null) {
                this.M = t9dVar2.expires;
            } else {
                this.M = 0;
            }
            this.L = this.y.first_name + this.y.last_name;
        } else {
            iqb iqbVar5 = this.H;
            if (iqbVar5 != null) {
                this.L = iqbVar5.monoforum ? xq4.i(i3, iqbVar5, false) : iqbVar5.title;
            }
        }
        this.N = fileLocation2;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            t();
        }
        postInvalidate();
    }

    public final void x(boolean z, s8d s8dVar, iqb iqbVar, boolean z2) {
        boolean z3 = rf6.a0;
        cn cnVar = this.x0;
        cnVar.a = z3;
        int i = this.Q;
        wue wueVar = this.w;
        if (s8dVar == null || this.I != null || this.O || !gg7.w1(i).v2(s8dVar.id)) {
            if (this.L0) {
                if (z) {
                    cnVar.g(new in2(ave.c1, ave.g1, 0, 0), z2);
                    cnVar.k(null);
                } else if (s8dVar != null && !this.O && nth.f(s8dVar.emoji_status) != 0) {
                    cnVar.j(nth.f(s8dVar.emoji_status), z2);
                    cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
                }
            }
            if (!this.L0 || iqbVar == null || this.O || nth.f(iqbVar.emoji_status) == 0) {
                if (this.L0 && s8dVar != null && !this.O) {
                    gg7.w1(i);
                    if (gg7.J2(s8dVar)) {
                        cnVar.g(kq8.d().e, z2);
                        cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
                    }
                }
                cnVar.g(null, z2);
                cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            } else {
                cnVar.j(nth.f(iqbVar.emoji_status), z2);
                cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            }
        } else {
            cnVar.g(null, z2);
            cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
        }
        long c = s8dVar != null ? nth.c(s8dVar) : iqbVar != null ? nth.c(iqbVar) : 0L;
        cn cnVar2 = this.w0;
        if (c == 0 || this.O) {
            cnVar2.g(null, z2);
        } else {
            cnVar2.j(c, z2);
        }
        cnVar2.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
    }
}

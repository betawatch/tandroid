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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t39 extends hh0 implements uv7, tie {
    public qfe A0;
    public Paint B0;
    public final l61 C0;
    public final RectF D0;
    public final ji2 E0;
    public boolean F0;
    public d8f G0;
    public tub H;
    public w7f H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public ex2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final l61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public qfe P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public ot8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public pc1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public mg8 f;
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
    public final sn q0;
    public final sd0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final wie w;
    public final an w0;
    public dpc x;
    public final an x0;
    public qzc y;
    public final qeb y0;
    public final RectF z0;

    public t39(Context context, wie wieVar) {
        super(context);
        this.Q = b6f.w0;
        this.i0 = nm.M(19.0f);
        this.q0 = new sn(this, 0L, 350L, h63.h);
        this.y0 = new qeb(null, false);
        this.z0 = new RectF();
        this.C0 = new l61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new l61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = cke.b;
        this.w = wieVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(nm.M(23.0f));
        this.r = new sd0((wie) null);
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.E0 = ji2Var;
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        addView(ji2Var);
        an anVar = new an(nm.M(20.0f), this);
        this.w0 = anVar;
        anVar.setCallback(this);
        an anVar2 = new an(nm.M(20.0f), this);
        this.x0 = anVar2;
        anVar2.setCallback(this);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.j6));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            invalidate();
            return;
        }
        if (i == yv7.o3) {
            qzc qzcVar = this.y;
            slc slcVar = null;
            slcVar = null;
            slcVar = null;
            slcVar = null;
            int i3 = this.Q;
            if (qzcVar == null) {
                tub tubVar = this.H;
                if (tubVar == null) {
                    ex2 ex2Var = this.J;
                    if (ex2Var == null) {
                        return;
                    }
                    if (this.p0 && ex2Var.m != null) {
                        slcVar = gj7.w1(i3).T2(this.J.m.id);
                    }
                } else if (tubVar.send_paid_messages_stars != 0) {
                    ulc ulcVar = new ulc();
                    ulcVar.stars_amount = tubVar.send_paid_messages_stars;
                    slcVar = ulcVar;
                }
            } else if (this.p0) {
                slcVar = gj7.w1(i3).T2(this.y.id);
            }
            boolean z = slcVar instanceof vlc;
            if (this.r0 == z && this.s0 == fj3.j(slcVar)) {
                return;
            }
            this.r0 = z;
            this.s0 = fj3.j(slcVar);
            invalidate();
        }
    }

    public tub getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public qzc getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        yv7.e().b(this, yv7.r4);
        if (this.p0) {
            yv7.e().b(this, yv7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        yv7.e().n(this, yv7.r4);
        if (this.p0) {
            yv7.e().n(this, yv7.o3);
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
        ot8 ot8Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        wie wieVar = this.w;
        if (z) {
            Paint c = (!this.I0 || wieVar == null) ? null : wieVar.c("paintDivider");
            if (c == null) {
                c = aje.h0;
            }
            Paint paint = c;
            if (ki6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - nm.M(nm.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(nm.M(nm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.U) {
            hh0.r(this.V, this.W, aje.X0);
            aje.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = ki6.a0;
            an anVar = this.w0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.R + nm.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.R - nm.M(3.0f)) - anVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - nm.M(3.0f)) - anVar.s);
                hh0.s(anVar, ceil, ((this.T.getHeight() - anVar.s) / 2.0f) + this.S);
                anVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.R, this.S);
                this.T.draw(canvas2);
                canvas2.restore();
                boolean z3 = ki6.a0;
                an anVar2 = this.x0;
                hh0.s(anVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - nm.M(3.0f)) - anVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - nm.M(3.0f)) - anVar2.s) : (int) (this.T.getLineRight(0) + this.R + nm.M(f)), ((this.T.getHeight() - anVar2.s) / 2.0f) + this.S);
                anVar2.draw(canvas2);
                if (this.o0) {
                    e2a e2aVar = aje.f1;
                    int M = ki6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - nm.M(f)) - e2aVar.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - nm.M(f)) - e2aVar.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + nm.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    e2aVar.getClass();
                    hh0.s(e2aVar, M, ((height - nm.M(16.0f)) / 2.0f) + f6);
                    e2aVar.draw(canvas2);
                }
            }
            f = 6.0f;
            hh0.s(anVar, ceil, ((this.T.getHeight() - anVar.s) / 2.0f) + this.S);
            anVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = ki6.a0;
            an anVar22 = this.x0;
            hh0.s(anVar22, !z32 ? this.T.getLineLeft(0) == 0.0f ? (this.R - nm.M(3.0f)) - anVar22.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - nm.M(3.0f)) - anVar22.s) : (int) (this.T.getLineRight(0) + this.R + nm.M(f)), ((this.T.getHeight() - anVar22.s) / 2.0f) + this.S);
            anVar22.draw(canvas2);
            if (this.o0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.A0 == null || this.B0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = aje.u0(aje.xi, wieVar);
            this.B0.setColor(aje.q1(0.1f, u0));
            int M2 = nm.M(12.66f) + ((int) this.A0.j());
            int M3 = nm.M(17.33f);
            float M4 = ki6.a0 ? nm.M(12.0f) : ss6.A(12.0f, getWidth(), M2);
            int i = this.S;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.z0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-nm.M(f), -nm.M(f));
            canvas2.save();
            float a = this.C0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.S);
            RectF rectF2 = nm.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.B0);
            this.A0.c(nm.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.v0 != null) {
            canvas2.save();
            canvas2.translate(this.u0 + this.e0, nm.M(this.Q0 ? 35.0f : 33.0f) + this.f0);
            this.v0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.l0;
        int i2 = this.i0;
        if (staticLayout2 != null) {
            int M5 = this.j0 - nm.M(5.5f);
            float M6 = nm.M(11.0f) + M5 + this.k0;
            float M7 = nm.M(23.0f) + i2;
            RectF rectF3 = this.D0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = nm.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, gj7.w1(this.Q).t2(this.K, 0L, null) ? aje.v0 : aje.t0);
            canvas2.save();
            canvas2.translate(this.j0, nm.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            pc1 pc1Var = this.b0;
            int v0 = aje.v0(null, aje.O8, false);
            int v02 = aje.v0(null, aje.Q8, false);
            pc1Var.g.setColor(v0);
            wu9 wu9Var = pc1Var.e;
            if (wu9Var != null) {
                aje.G1(wu9Var, v02, true);
            }
            RectF rectF4 = nm.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, nm.M(f4) + i2);
            rectF4.inset(-nm.M(f2), -nm.M(f5));
            pc1 pc1Var2 = this.b0;
            pc1Var2.i = false;
            pc1Var2.c = 0;
            pc1Var2.a(rectF4);
            pc1 pc1Var3 = this.b0;
            pc1Var3.n = true;
            pc1Var3.c(canvas2, pc1Var3.g);
            wu9 wu9Var2 = pc1Var3.e;
            if (wu9Var2 != null) {
                wu9Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, nm.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            tub tubVar = this.H;
            qeb qebVar = this.y0;
            if (tubVar == null || !tubVar.monoforum) {
                qzc qzcVar = this.y;
                if (qzcVar != null) {
                    teb.h(qzcVar.id, canvas2, imageReceiver, qebVar);
                } else if (tubVar != null) {
                    if (pe2.Y(tubVar)) {
                        Drawable drawable = aje.P0;
                        RectF rectF5 = qebVar.F;
                        RectF rectF6 = qebVar.F;
                        ru3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    teb.h(-this.H.id, canvas2, imageReceiver, qebVar);
                } else {
                    imageReceiver.i0(qebVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                mg8 mg8Var = this.f;
                if (mg8Var == null) {
                    mg8Var = new mg8();
                    this.f = mg8Var;
                }
                RectF rectF7 = qebVar.F;
                RectF rectF8 = qebVar.F;
                mg8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.i0(rectF8);
                imageReceiver.g(canvas2);
                canvas2.restore();
            }
        }
        float e = this.q0.e(this.r0);
        if (e > 0.0f) {
            float r = imageReceiver.r() + nm.M(14.0f);
            float q = imageReceiver.q() + nm.M(f2);
            canvas2.save();
            aje.q0.setColor(aje.u0(aje.X5, wieVar));
            canvas2.drawCircle(q, r, nm.M(11.33f) * e, aje.q0);
            ot8 ot8Var2 = this.S0;
            if (ot8Var2 == null) {
                ot8Var = new ot8(aje.uk, aje.vk, -1, -1, this.w);
                this.S0 = ot8Var;
            } else {
                ot8Var = ot8Var2;
            }
            ot8Var.d((int) (q - nm.M(10.0f)), 0.0f, (int) (r - nm.M(10.0f)), (int) (nm.M(10.0f) + q), 0.0f, (int) (nm.M(10.0f) + r));
            canvas2.drawCircle(q, r, nm.M(10.0f) * e, this.S0.f);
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
        float M8 = nm.M(28.0f) + this.P0.c;
        float M9 = ki6.a0 ? nm.M(15.0f) : (getWidth() - M8) - nm.M(15.0f);
        float M10 = nm.M(28.0f);
        int v03 = aje.v0(null, aje.xi, false);
        Paint paint2 = this.N0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.O0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.M0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.P0.c(M9 + nm.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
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
            sb.append(ki6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ji2 ji2Var = this.E0;
        if (ji2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ji2Var.a.q);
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
        ji2 ji2Var = this.E0;
        if (ji2Var != null) {
            int M = ki6.a0 ? (i3 - i) - nm.M(42.0f) : nm.M(42.0f);
            int M2 = nm.M(36.0f);
            ji2Var.layout(M, M2, ji2Var.getMeasuredWidth() + M, ji2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            u();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ji2 ji2Var = this.E0;
        if (ji2Var != null) {
            ji2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.Q0 ? nm.M(56.0f) : nm.M(60.0f) + (this.P ? 1 : 0));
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
        pc1 pc1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            l61 l61Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                l61Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (l61Var.i) {
                        this.G0.a(this.y);
                    }
                    l61Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    l61Var.c(false);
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
            l61 l61Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                l61Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (l61Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    l61Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    l61Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((pc1Var = this.b0) == null || !pc1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(dpc dpcVar) {
        this.x = dpcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(w7f w7fVar) {
        this.H0 = w7fVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        qfe qfeVar = this.P0;
        if (qfeVar == null) {
            qfeVar = new qfe(ki6.M0(2131752966, null), 14.0f, nm.o());
            this.P0 = qfeVar;
        }
        if (z) {
            i = nm.M(30.0f) + ((int) qfeVar.c);
        } else {
            i = 0;
        }
        if (ki6.a0) {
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

    public final void u() {
        tub O0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        n0d n0dVar;
        int i;
        int M;
        this.U = false;
        this.n0 = false;
        this.o0 = false;
        TLRPC.EncryptedChat encryptedChat = this.I;
        int i2 = this.Q;
        if (encryptedChat != null) {
            this.U = true;
            this.K = fj3.E(encryptedChat.id);
            if (ki6.a0) {
                this.V = (getMeasuredWidth() - nm.M(nm.C + 2)) - aje.X0.getIntrinsicWidth();
                this.R = nm.M(11.0f);
            } else {
                this.V = nm.M(nm.C);
                this.R = aje.X0.getIntrinsicWidth() + nm.M(r2 + 4);
            }
            this.W = nm.M(22.0f);
            y(false, null, null, false);
        } else {
            tub tubVar = this.H;
            if (tubVar != null) {
                this.K = -tubVar.id;
                this.n0 = tubVar.verified;
                if (tubVar.monoforum && (O0 = gj7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = O0.verified;
                }
                if (ki6.a0) {
                    this.R = nm.M(11.0f);
                } else {
                    this.R = nm.M(nm.C);
                }
                y(this.n0, null, this.H, false);
            } else {
                qzc qzcVar = this.y;
                if (qzcVar != null) {
                    this.K = qzcVar.id;
                    if (ki6.a0) {
                        this.R = nm.M(11.0f);
                    } else {
                        this.R = nm.M(nm.C);
                    }
                    this.W = nm.M(21.0f);
                    qzc qzcVar2 = this.y;
                    boolean z = qzcVar2 != null && this.I == null && !this.O && gj7.w1(i2).v2(qzcVar2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        gj7.w1(i2);
                    }
                    y(this.n0, this.y, null, false);
                    if (this.o0) {
                        aje.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (ki6.a0) {
                        this.R = nm.M(11.0f);
                    } else {
                        this.R = nm.M(nm.C);
                    }
                    if (this.b0 == null) {
                        pc1 pc1Var = new pc1(this);
                        this.b0 = pc1Var;
                        pc1Var.h = new qy8(this, (byte) 8);
                    }
                }
            }
        }
        if (ki6.a0) {
            this.u0 = nm.M(11.0f);
        } else {
            this.u0 = nm.M(nm.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(ki6.M0(2131745397, null)).append((CharSequence) " i");
                so2 so2Var = new so2(R.drawable.ic_ab_other, 0);
                so2Var.L = 0.55f;
                so2Var.M = 0.55f;
                so2Var.K = 0.7f;
                so2Var.r = -nm.M(2.0f);
                so2Var.s = 0.0f;
                append.setSpan(so2Var, append.length() - 1, append.length(), 33);
                this.A0 = new qfe(append, 12.0f, null);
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
        tub tubVar2 = this.H;
        wie wieVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (tubVar2 != null) {
            charSequence4 = charSequence3;
            if (tubVar2.monoforum) {
                tub O02 = gj7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (O02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.V(O02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131747981, null));
                    spannableStringBuilder.setSpan(new gk4(ki6.M0(2131747981, null), aje.s6, wieVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = nm.G2(nm.E2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = nm.G2(nm.E2(tubVar2.title));
            }
        } else if (charSequence3 == null) {
            qzc qzcVar3 = this.y;
            charSequence4 = charSequence3;
            if (qzcVar3 != null) {
                charSequence4 = nm.G2(nm.E2(n6f.r(qzcVar3)));
            }
        }
        CharSequence O2 = nm.O2(charSequence4);
        if (TextUtils.isEmpty(O2)) {
            qzc qzcVar4 = this.y;
            O2 = (qzcVar4 == null || TextUtils.isEmpty(qzcVar4.phone)) ? ki6.M0(2131748970, null) : emb.l(new StringBuilder("+"), this.y.phone, sf8.g());
        }
        if (this.I0) {
            if (this.J0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.J0 = textPaint2;
                textPaint2.setTypeface(nm.o());
            }
            this.J0.setTextSize(nm.M(this.Q0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.I;
            TextPaint textPaint3 = this.J0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(aje.u0(aje.T8, wieVar));
            } else {
                textPaint3.setColor(aje.u0(aje.R8, wieVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? aje.B0 : aje.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (ki6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - nm.M(nm.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - nm.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= aje.X0.getIntrinsicWidth() + nm.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M2 = nm.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M2;
            this.a0 = i3;
            if (ki6.a0) {
                this.R += M2;
            }
        }
        if (this.J != null) {
            int measureText = (int) (aje.I0.measureText(ki6.M0(2131748816, null)) + 1.0f);
            this.c0 = new StaticLayout(ki6.M0(2131748816, null), aje.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (ki6.a0) {
                this.d0 = nm.M(16.0f) + nm.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - nm.M(19.0f)) - nm.M(16.0f);
            }
            i3 = vs8.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int X0 = gj7.w1(i2).X0((yxb) gj7.w1(i2).W.f(this.K));
            if (X0 != 0) {
                this.h0 = X0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(X0);
                this.k0 = Math.max(nm.M(12.0f), (int) Math.ceil(aje.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, aje.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = nm.M(18.0f) + this.k0;
                this.a0 -= M3;
                paddingRight -= M3;
                if (ki6.a0) {
                    this.j0 = nm.M(19.0f);
                    this.R += M3;
                    this.u0 += M3;
                } else {
                    this.j0 = (getMeasuredWidth() - this.k0) - nm.M(19.0f);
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
        an anVar = this.w0;
        boolean d = anVar.d();
        int i5 = anVar.s;
        if (!d) {
            if (ki6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        an anVar2 = this.x0;
        if (!anVar2.d() && !ki6.a0) {
            this.a0 -= anVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = aje.f1.getIntrinsicWidth() + nm.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (ki6.a0) {
                this.R += intrinsicWidth;
            }
        }
        int i6 = this.a0;
        if (i6 < 0) {
            this.a0 = 0;
            i6 = 0;
        }
        float M4 = i6 - nm.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(O2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = nz3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = aje.N0;
        tub tubVar3 = this.H;
        if (tubVar3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                qzc qzcVar5 = this.y;
                if (qzcVar5 == null) {
                    charSequence = null;
                } else if (gj7.O2(qzcVar5)) {
                    charSequence = ki6.M0(2131743774, null);
                } else {
                    qzc qzcVar6 = this.y;
                    if (qzcVar6.bot) {
                        int i8 = qzcVar6.bot_active_users;
                        charSequence = i8 != 0 ? ki6.H(' ', "BotUsersShort", i8) : ki6.M0(2131753111, null);
                    } else {
                        long j = qzcVar6.id;
                        if (j == 489000) {
                            charSequence = ki6.M0(2131743065, null);
                        } else if (n6f.C(j)) {
                            charSequence = ki6.M0(2131745117, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = ki6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = aje.M0;
                            }
                            qzc qzcVar7 = this.y;
                            if (qzcVar7 != null && (qzcVar7.id == b6f.h(i2).e() || ((n0dVar = this.y.status) != null && n0dVar.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = aje.M0;
                                charSequence = ki6.M0(2131747391, null);
                            }
                        }
                    }
                }
            }
            if (this.O || n6f.B(this.y)) {
                this.S = nm.M(20.0f);
                charSequence = null;
            }
        } else {
            if (pe2.Y(tubVar3)) {
                charSequence = ki6.M0(2131751913, null).toLowerCase();
            } else {
                boolean V = pe2.V(this.H);
                tub tubVar4 = this.H;
                if (V) {
                    int i9 = tubVar4.participants_count;
                    charSequence = i9 != 0 ? ki6.H(',', "Subscribers", i9) : !pe2.t0(tubVar4) ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131752247, null).toLowerCase();
                } else {
                    int i10 = tubVar4.participants_count;
                    charSequence = i10 != 0 ? ki6.H(',', "Members", i10) : tubVar4.has_geo ? ki6.M0(2131748281, null) : pe2.p0(tubVar4) ? ki6.M0(2131747982, null) : !pe2.t0(this.H) ? ki6.M0(2131748280, null).toLowerCase() : ki6.M0(2131748277, null).toLowerCase();
                }
            }
            this.S = nm.M(19.0f);
        }
        if (this.I0) {
            TextPaint textPaint6 = this.K0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.K0 = textPaint6;
            }
            textPaint6.setTextSize(nm.M(this.Q0 ? 13.0f : 15.0f));
            if (textPaint5 == aje.N0) {
                this.K0.setColor(aje.u0(aje.u6, wieVar));
            } else if (textPaint5 == aje.M0) {
                this.K0.setColor(aje.u0(aje.j6, wieVar));
            }
            textPaint5 = this.K0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.S = nm.M(20.0f);
            this.v0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - nm.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.v0 = staticLayout;
            this.S = nm.M(9.0f);
            this.W -= nm.M(10.0f);
        }
        if (ki6.a0) {
            M = (getMeasuredWidth() - nm.M(57.0f)) - getPaddingRight();
        } else {
            M = nm.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, nm.M(this.Q0 ? 6.0f : 7.0f), nm.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, nm.M(this.Q0 ? 44.0f : 46.0f) + nm.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = ki6.a0;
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
            this.R = nm.M(1.0f) + this.R;
            this.S = nm.M(1.0f) + this.S;
        }
    }

    @Override // tie
    public final void updateColors() {
        int i = this.U0;
        int i2 = cke.b;
        if (i == i2) {
            if (this.T == null || getMeasuredWidth() <= 0) {
                return;
            }
            u();
            return;
        }
        this.U0 = i2;
        try {
            x(0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void v(boolean z, boolean z2) {
        ji2 ji2Var = this.E0;
        if (ji2Var == null) {
            return;
        }
        ji2Var.a(z, z2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof qzc;
        int i = this.Q;
        slc slcVar = null;
        ulc ulcVar = null;
        slcVar = null;
        if (z3) {
            this.y = (qzc) obj;
            this.H = null;
            this.J = null;
            slc T2 = this.p0 ? gj7.w1(i).T2(this.y.id) : null;
            this.r0 = T2 instanceof vlc;
            this.s0 = fj3.j(T2);
            setOpenBotButton(this.F0 && this.y.bot_has_main_app);
        } else if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            this.H = tubVar;
            this.y = null;
            this.J = null;
            if (tubVar.send_paid_messages_stars != 0) {
                ulcVar = new ulc();
                ulcVar.stars_amount = tubVar.send_paid_messages_stars;
            }
            this.r0 = false;
            this.s0 = fj3.j(ulcVar);
            setOpenBotButton(false);
        } else if (obj instanceof ex2) {
            ex2 ex2Var = (ex2) obj;
            this.J = ex2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && ex2Var.m != null) {
                slcVar = gj7.w1(i).T2(this.J.m.id);
            }
            this.r0 = slcVar instanceof vlc;
            this.s0 = fj3.j(slcVar);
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

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        Drawable drawable;
        TLRPC.FileLocation fileLocation;
        int M;
        yxb yxbVar;
        String i2;
        boolean z;
        qzc qzcVar;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        qzc qzcVar2 = this.y;
        ImageReceiver imageReceiver = this.n;
        int i3 = this.Q;
        sd0 sd0Var = this.r;
        TLRPC.FileLocation fileLocation3 = null;
        if (qzcVar2 != null) {
            sd0Var.p(qzcVar2);
            if (n6f.B(this.y)) {
                sd0Var.f(12);
                imageReceiver.b0(null, null, sd0Var, null, null, 0);
            } else if (this.O) {
                sd0Var.f(1);
                imageReceiver.b0(null, null, sd0Var, null, null, 0);
            } else {
                qzc qzcVar3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.Y(yt5.m(i3, 1, qzcVar3), "50_50", yt5.m(b6f.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = sd0Var;
                fileLocation = fileLocation3;
                imageReceiver.Y(yt5.m(i3, 1, qzcVar3), "50_50", yt5.m(b6f.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            tub tubVar = this.H;
            if (tubVar != null) {
                TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (tubVar.monoforum) {
                            sd0Var.o(tubVar);
                            imageReceiver.Y(yt5.m(i3, 1, this.H), "50_50", yt5.m(b6f.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            kt4.o(i3, tubVar, sd0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = sd0Var;
                fileLocation = fileLocation3;
                if (tubVar.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                ex2 ex2Var = this.J;
                if (ex2Var != null) {
                    sd0Var.j(0L, ex2Var.i, ex2Var.j, null);
                    imageReceiver.b0(null, null, sd0Var, null, null, 0);
                } else {
                    sd0Var.j(0L, null, null, null);
                    imageReceiver.b0(null, null, sd0Var, null, null, 0);
                }
            }
        }
        if (pe2.Y(this.H)) {
            int M2 = nm.M(46.0f);
            Rect rect = ru3.a;
            M = (M2 * 20) / 72;
        } else {
            tub tubVar2 = this.H;
            if (tubVar2 == null || !tubVar2.monoforum) {
                M = nm.M(this.R0 ? 10.0f : (tubVar2 == null || !tubVar2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.o0(M);
        if (i != 0) {
            int i4 = gj7.A5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.H == null)) && ((fileLocation2 = this.N) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
            if (!z2 && (i & 4) != 0 && (qzcVar = this.y) != null) {
                n0d n0dVar = qzcVar.status;
                if ((n0dVar != null ? n0dVar.expires : 0) != this.M) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                qzc qzcVar4 = this.y;
                if (qzcVar4 == null) {
                    tub tubVar3 = this.H;
                    if (tubVar3 != null) {
                        z = tubVar3.verified;
                    }
                } else {
                    z = qzcVar4.verified;
                }
                y(z, qzcVar4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    tub tubVar4 = this.H;
                    i2 = tubVar4.monoforum ? kt4.i(i3, tubVar4, false) : tubVar4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (yxbVar = (yxb) gj7.w1(i3).W.f(this.K)) == null || gj7.w1(i3).X0(yxbVar) == this.h0) ? z2 : true)) {
                return;
            }
        }
        qzc qzcVar5 = this.y;
        if (qzcVar5 != null) {
            n0d n0dVar2 = qzcVar5.status;
            if (n0dVar2 != null) {
                this.M = n0dVar2.expires;
            } else {
                this.M = 0;
            }
            this.L = this.y.first_name + this.y.last_name;
        } else {
            tub tubVar5 = this.H;
            if (tubVar5 != null) {
                this.L = tubVar5.monoforum ? kt4.i(i3, tubVar5, false) : tubVar5.title;
            }
        }
        this.N = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            u();
        }
        postInvalidate();
    }

    public final void y(boolean z, qzc qzcVar, tub tubVar, boolean z2) {
        boolean z3 = ki6.a0;
        an anVar = this.x0;
        anVar.a = z3;
        int i = this.Q;
        wie wieVar = this.w;
        if (qzcVar == null || this.I != null || this.O || !gj7.w1(i).v2(qzcVar.id)) {
            if (this.L0) {
                if (z) {
                    anVar.g(new vo2(aje.c1, aje.g1, 0, 0), z2);
                    anVar.k(null);
                } else if (qzcVar != null && !this.O && fj3.f(qzcVar.emoji_status) != 0) {
                    anVar.j(fj3.f(qzcVar.emoji_status), z2);
                    anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
                }
            }
            if (!this.L0 || tubVar == null || this.O || fj3.f(tubVar.emoji_status) == 0) {
                if (this.L0 && qzcVar != null && !this.O) {
                    gj7.w1(i);
                    if (gj7.J2(qzcVar)) {
                        anVar.g(pt8.d().e, z2);
                        anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
                    }
                }
                anVar.g(null, z2);
                anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            } else {
                anVar.j(fj3.f(tubVar.emoji_status), z2);
                anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            }
        } else {
            anVar.g(null, z2);
            anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
        }
        long c = qzcVar != null ? fj3.c(qzcVar) : tubVar != null ? fj3.c(tubVar) : 0L;
        an anVar2 = this.w0;
        if (c == 0 || this.O) {
            anVar2.g(null, z2);
        } else {
            anVar2.j(c, z2);
        }
        anVar2.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
    }
}

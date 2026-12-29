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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l59 extends hh0 implements ax7, rle {
    public mie A0;
    public Paint B0;
    public final m61 C0;
    public final RectF D0;
    public final ki2 E0;
    public boolean F0;
    public ubf G0;
    public bxb H;
    public nbf H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public gx2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final m61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public mie P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public gv8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public qc1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public fi8 f;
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
    public final ule w;
    public final an w0;
    public vrc x;
    public final an x0;
    public k2d y;
    public final jgb y0;
    public final RectF z0;

    public l59(Context context, ule uleVar) {
        super(context);
        this.Q = t9f.w0;
        this.i0 = nm.M(19.0f);
        this.q0 = new sn(this, 0L, 350L, i63.h);
        this.y0 = new jgb(null, false);
        this.z0 = new RectF();
        this.C0 = new m61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new m61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = ane.b;
        this.w = uleVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(nm.M(23.0f));
        this.r = new sd0((ule) null);
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.E0 = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var);
        an anVar = new an(nm.M(20.0f), this);
        this.w0 = anVar;
        anVar.setCallback(this);
        an anVar2 = new an(nm.M(20.0f), this);
        this.x0 = anVar2;
        anVar2.setCallback(this);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.j6));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            invalidate();
            return;
        }
        if (i == ex7.o3) {
            k2d k2dVar = this.y;
            koc kocVar = null;
            kocVar = null;
            kocVar = null;
            kocVar = null;
            int i3 = this.Q;
            if (k2dVar == null) {
                bxb bxbVar = this.H;
                if (bxbVar == null) {
                    gx2 gx2Var = this.J;
                    if (gx2Var == null) {
                        return;
                    }
                    if (this.p0 && gx2Var.m != null) {
                        kocVar = mk7.w1(i3).R2(this.J.m.id);
                    }
                } else if (bxbVar.send_paid_messages_stars != 0) {
                    moc mocVar = new moc();
                    mocVar.stars_amount = bxbVar.send_paid_messages_stars;
                    kocVar = mocVar;
                }
            } else if (this.p0) {
                kocVar = mk7.w1(i3).R2(this.y.id);
            }
            boolean z = kocVar instanceof noc;
            if (this.r0 == z && this.s0 == gj3.j(kocVar)) {
                return;
            }
            this.r0 = z;
            this.s0 = gj3.j(kocVar);
            invalidate();
        }
    }

    public bxb getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public k2d getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        ex7.e().b(this, ex7.r4);
        if (this.p0) {
            ex7.e().b(this, ex7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        ex7.e().n(this, ex7.r4);
        if (this.p0) {
            ex7.e().n(this, ex7.o3);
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
        gv8 gv8Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        ule uleVar = this.w;
        if (z) {
            Paint c = (!this.I0 || uleVar == null) ? null : uleVar.c("paintDivider");
            if (c == null) {
                c = yle.h0;
            }
            Paint paint = c;
            if (fj6.a0) {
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
            hh0.r(this.V, this.W, yle.X0);
            yle.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = fj6.a0;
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
                boolean z3 = fj6.a0;
                an anVar2 = this.x0;
                hh0.s(anVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - nm.M(3.0f)) - anVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - nm.M(3.0f)) - anVar2.s) : (int) (this.T.getLineRight(0) + this.R + nm.M(f)), ((this.T.getHeight() - anVar2.s) / 2.0f) + this.S);
                anVar2.draw(canvas2);
                if (this.o0) {
                    z3a z3aVar = yle.f1;
                    int M = fj6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - nm.M(f)) - z3aVar.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - nm.M(f)) - z3aVar.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + nm.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    z3aVar.getClass();
                    hh0.s(z3aVar, M, ((height - nm.M(16.0f)) / 2.0f) + f6);
                    z3aVar.draw(canvas2);
                }
            }
            f = 6.0f;
            hh0.s(anVar, ceil, ((this.T.getHeight() - anVar.s) / 2.0f) + this.S);
            anVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = fj6.a0;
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
            int u0 = yle.u0(yle.xi, uleVar);
            this.B0.setColor(yle.q1(0.1f, u0));
            int M2 = nm.M(12.66f) + ((int) this.A0.j());
            int M3 = nm.M(17.33f);
            float M4 = fj6.a0 ? nm.M(12.0f) : zt6.A(12.0f, getWidth(), M2);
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
            canvas2.drawRoundRect(rectF3, f9, f9, mk7.w1(this.Q).t2(this.K, 0L, null) ? yle.v0 : yle.t0);
            canvas2.save();
            canvas2.translate(this.j0, nm.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            qc1 qc1Var = this.b0;
            int v0 = yle.v0(null, yle.O8, false);
            int v02 = yle.v0(null, yle.Q8, false);
            qc1Var.g.setColor(v0);
            qw9 qw9Var = qc1Var.e;
            if (qw9Var != null) {
                yle.G1(qw9Var, v02, true);
            }
            RectF rectF4 = nm.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, nm.M(f4) + i2);
            rectF4.inset(-nm.M(f2), -nm.M(f5));
            qc1 qc1Var2 = this.b0;
            qc1Var2.i = false;
            qc1Var2.c = 0;
            qc1Var2.a(rectF4);
            qc1 qc1Var3 = this.b0;
            qc1Var3.n = true;
            qc1Var3.c(canvas2, qc1Var3.g);
            qw9 qw9Var2 = qc1Var3.e;
            if (qw9Var2 != null) {
                qw9Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, nm.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            bxb bxbVar = this.H;
            jgb jgbVar = this.y0;
            if (bxbVar == null || !bxbVar.monoforum) {
                k2d k2dVar = this.y;
                if (k2dVar != null) {
                    mgb.h(k2dVar.id, canvas2, imageReceiver, jgbVar);
                } else if (bxbVar != null) {
                    if (qe2.Y(bxbVar)) {
                        Drawable drawable = yle.P0;
                        RectF rectF5 = jgbVar.F;
                        RectF rectF6 = jgbVar.F;
                        su3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    mgb.h(-this.H.id, canvas2, imageReceiver, jgbVar);
                } else {
                    imageReceiver.i0(jgbVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                fi8 fi8Var = this.f;
                if (fi8Var == null) {
                    fi8Var = new fi8();
                    this.f = fi8Var;
                }
                RectF rectF7 = jgbVar.F;
                RectF rectF8 = jgbVar.F;
                fi8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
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
            yle.q0.setColor(yle.u0(yle.X5, uleVar));
            canvas2.drawCircle(q, r, nm.M(11.33f) * e, yle.q0);
            gv8 gv8Var2 = this.S0;
            if (gv8Var2 == null) {
                gv8Var = new gv8(yle.uk, yle.vk, -1, -1, this.w);
                this.S0 = gv8Var;
            } else {
                gv8Var = gv8Var2;
            }
            gv8Var.d((int) (q - nm.M(10.0f)), 0.0f, (int) (r - nm.M(10.0f)), (int) (nm.M(10.0f) + q), 0.0f, (int) (nm.M(10.0f) + r));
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
        float M9 = fj6.a0 ? nm.M(15.0f) : (getWidth() - M8) - nm.M(15.0f);
        float M10 = nm.M(28.0f);
        int v03 = yle.v0(null, yle.xi, false);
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
            sb.append(fj6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ki2 ki2Var = this.E0;
        if (ki2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ki2Var.a.q);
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
        ki2 ki2Var = this.E0;
        if (ki2Var != null) {
            int M = fj6.a0 ? (i3 - i) - nm.M(42.0f) : nm.M(42.0f);
            int M2 = nm.M(36.0f);
            ki2Var.layout(M, M2, ki2Var.getMeasuredWidth() + M, ki2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            u();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ki2 ki2Var = this.E0;
        if (ki2Var != null) {
            ki2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30));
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
        qc1 qc1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            m61 m61Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                m61Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (m61Var.i) {
                        this.G0.a(this.y);
                    }
                    m61Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    m61Var.c(false);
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
            m61 m61Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                m61Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (m61Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    m61Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    m61Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((qc1Var = this.b0) == null || !qc1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(vrc vrcVar) {
        this.x = vrcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(nbf nbfVar) {
        this.H0 = nbfVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        mie mieVar = this.P0;
        if (mieVar == null) {
            mieVar = new mie(fj6.M0(2131752966, null), 14.0f, nm.o());
            this.P0 = mieVar;
        }
        if (z) {
            i = nm.M(30.0f) + ((int) mieVar.c);
        } else {
            i = 0;
        }
        if (fj6.a0) {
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
        bxb O0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        h3d h3dVar;
        int i;
        int M;
        this.U = false;
        this.n0 = false;
        this.o0 = false;
        TLRPC.EncryptedChat encryptedChat = this.I;
        int i2 = this.Q;
        if (encryptedChat != null) {
            this.U = true;
            this.K = gj3.E(encryptedChat.id);
            if (fj6.a0) {
                this.V = (getMeasuredWidth() - nm.M(nm.C + 2)) - yle.X0.getIntrinsicWidth();
                this.R = nm.M(11.0f);
            } else {
                this.V = nm.M(nm.C);
                this.R = yle.X0.getIntrinsicWidth() + nm.M(r2 + 4);
            }
            this.W = nm.M(22.0f);
            y(false, null, null, false);
        } else {
            bxb bxbVar = this.H;
            if (bxbVar != null) {
                this.K = -bxbVar.id;
                this.n0 = bxbVar.verified;
                if (bxbVar.monoforum && (O0 = mk7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = O0.verified;
                }
                if (fj6.a0) {
                    this.R = nm.M(11.0f);
                } else {
                    this.R = nm.M(nm.C);
                }
                y(this.n0, null, this.H, false);
            } else {
                k2d k2dVar = this.y;
                if (k2dVar != null) {
                    this.K = k2dVar.id;
                    if (fj6.a0) {
                        this.R = nm.M(11.0f);
                    } else {
                        this.R = nm.M(nm.C);
                    }
                    this.W = nm.M(21.0f);
                    k2d k2dVar2 = this.y;
                    boolean z = k2dVar2 != null && this.I == null && !this.O && mk7.w1(i2).v2(k2dVar2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        mk7.w1(i2);
                    }
                    y(this.n0, this.y, null, false);
                    if (this.o0) {
                        yle.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (fj6.a0) {
                        this.R = nm.M(11.0f);
                    } else {
                        this.R = nm.M(nm.C);
                    }
                    if (this.b0 == null) {
                        qc1 qc1Var = new qc1(this);
                        this.b0 = qc1Var;
                        qc1Var.h = new gz8(this, (byte) 10);
                    }
                }
            }
        }
        if (fj6.a0) {
            this.u0 = nm.M(11.0f);
        } else {
            this.u0 = nm.M(nm.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(fj6.M0(2131745364, null)).append((CharSequence) " i");
                to2 to2Var = new to2(R.drawable.ic_ab_other, 0);
                to2Var.L = 0.55f;
                to2Var.M = 0.55f;
                to2Var.K = 0.7f;
                to2Var.r = -nm.M(2.0f);
                to2Var.s = 0.0f;
                append.setSpan(to2Var, append.length() - 1, append.length(), 33);
                this.A0 = new mie(append, 12.0f, null);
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
        bxb bxbVar2 = this.H;
        ule uleVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (bxbVar2 != null) {
            charSequence4 = charSequence3;
            if (bxbVar2.monoforum) {
                bxb O02 = mk7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (O02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.V(O02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131747948, null));
                    spannableStringBuilder.setSpan(new hk4(fj6.M0(2131747948, null), yle.s6, uleVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = nm.G2(nm.E2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = nm.G2(nm.E2(bxbVar2.title));
            }
        } else if (charSequence3 == null) {
            k2d k2dVar3 = this.y;
            charSequence4 = charSequence3;
            if (k2dVar3 != null) {
                charSequence4 = nm.G2(nm.E2(faf.r(k2dVar3)));
            }
        }
        CharSequence O2 = nm.O2(charSequence4);
        if (TextUtils.isEmpty(O2)) {
            k2d k2dVar4 = this.y;
            O2 = (k2dVar4 == null || TextUtils.isEmpty(k2dVar4.phone)) ? fj6.M0(2131748970, null) : mob.l(new StringBuilder("+"), this.y.phone, kh8.g());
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
                textPaint3.setColor(yle.u0(yle.T8, uleVar));
            } else {
                textPaint3.setColor(yle.u0(yle.R8, uleVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? yle.B0 : yle.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (fj6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - nm.M(nm.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - nm.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= yle.X0.getIntrinsicWidth() + nm.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M2 = nm.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M2;
            this.a0 = i3;
            if (fj6.a0) {
                this.R += M2;
            }
        }
        if (this.J != null) {
            int measureText = (int) (yle.I0.measureText(fj6.M0(2131748816, null)) + 1.0f);
            this.c0 = new StaticLayout(fj6.M0(2131748816, null), yle.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (fj6.a0) {
                this.d0 = nm.M(16.0f) + nm.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - nm.M(19.0f)) - nm.M(16.0f);
            }
            i3 = nu8.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int X0 = mk7.w1(i2).X0((g0c) mk7.w1(i2).W.f(this.K));
            if (X0 != 0) {
                this.h0 = X0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(X0);
                this.k0 = Math.max(nm.M(12.0f), (int) Math.ceil(yle.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, yle.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = nm.M(18.0f) + this.k0;
                this.a0 -= M3;
                paddingRight -= M3;
                if (fj6.a0) {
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
            if (fj6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        an anVar2 = this.x0;
        if (!anVar2.d() && !fj6.a0) {
            this.a0 -= anVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = yle.f1.getIntrinsicWidth() + nm.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (fj6.a0) {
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
            ellipsize = oz3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = yle.N0;
        bxb bxbVar3 = this.H;
        if (bxbVar3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                k2d k2dVar5 = this.y;
                if (k2dVar5 == null) {
                    charSequence = null;
                } else if (mk7.O2(k2dVar5)) {
                    charSequence = fj6.M0(2131743740, null);
                } else {
                    k2d k2dVar6 = this.y;
                    if (k2dVar6.bot) {
                        int i8 = k2dVar6.bot_active_users;
                        charSequence = i8 != 0 ? fj6.H(' ', "BotUsersShort", i8) : fj6.M0(2131753111, null);
                    } else {
                        long j = k2dVar6.id;
                        if (j == 489000) {
                            charSequence = fj6.M0(2131743031, null);
                        } else if (faf.C(j)) {
                            charSequence = fj6.M0(2131745084, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = fj6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = yle.M0;
                            }
                            k2d k2dVar7 = this.y;
                            if (k2dVar7 != null && (k2dVar7.id == t9f.h(i2).e() || ((h3dVar = this.y.status) != null && h3dVar.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = yle.M0;
                                charSequence = fj6.M0(2131747358, null);
                            }
                        }
                    }
                }
            }
            if (this.O || faf.B(this.y)) {
                this.S = nm.M(20.0f);
                charSequence = null;
            }
        } else {
            if (qe2.Y(bxbVar3)) {
                charSequence = fj6.M0(2131751913, null).toLowerCase();
            } else {
                boolean V = qe2.V(this.H);
                bxb bxbVar4 = this.H;
                if (V) {
                    int i9 = bxbVar4.participants_count;
                    charSequence = i9 != 0 ? fj6.H(',', "Subscribers", i9) : !qe2.t0(bxbVar4) ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131752247, null).toLowerCase();
                } else {
                    int i10 = bxbVar4.participants_count;
                    charSequence = i10 != 0 ? fj6.H(',', "Members", i10) : bxbVar4.has_geo ? fj6.M0(2131748248, null) : qe2.p0(bxbVar4) ? fj6.M0(2131747949, null) : !qe2.t0(this.H) ? fj6.M0(2131748247, null).toLowerCase() : fj6.M0(2131748244, null).toLowerCase();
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
            if (textPaint5 == yle.N0) {
                this.K0.setColor(yle.u0(yle.u6, uleVar));
            } else if (textPaint5 == yle.M0) {
                this.K0.setColor(yle.u0(yle.j6, uleVar));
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
        if (fj6.a0) {
            M = (getMeasuredWidth() - nm.M(57.0f)) - getPaddingRight();
        } else {
            M = nm.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, nm.M(this.Q0 ? 6.0f : 7.0f), nm.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, nm.M(this.Q0 ? 44.0f : 46.0f) + nm.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = fj6.a0;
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

    @Override // rle
    public final void updateColors() {
        int i = this.U0;
        int i2 = ane.b;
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
            ug4.g(e, true);
        }
    }

    public final void v(boolean z, boolean z2) {
        ki2 ki2Var = this.E0;
        if (ki2Var == null) {
            return;
        }
        ki2Var.a(z, z2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof k2d;
        int i = this.Q;
        koc kocVar = null;
        moc mocVar = null;
        kocVar = null;
        if (z3) {
            this.y = (k2d) obj;
            this.H = null;
            this.J = null;
            koc R2 = this.p0 ? mk7.w1(i).R2(this.y.id) : null;
            this.r0 = R2 instanceof noc;
            this.s0 = gj3.j(R2);
            setOpenBotButton(this.F0 && this.y.bot_has_main_app);
        } else if (obj instanceof bxb) {
            bxb bxbVar = (bxb) obj;
            this.H = bxbVar;
            this.y = null;
            this.J = null;
            if (bxbVar.send_paid_messages_stars != 0) {
                mocVar = new moc();
                mocVar.stars_amount = bxbVar.send_paid_messages_stars;
            }
            this.r0 = false;
            this.s0 = gj3.j(mocVar);
            setOpenBotButton(false);
        } else if (obj instanceof gx2) {
            gx2 gx2Var = (gx2) obj;
            this.J = gx2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && gx2Var.m != null) {
                kocVar = mk7.w1(i).R2(this.J.m.id);
            }
            this.r0 = kocVar instanceof noc;
            this.s0 = gj3.j(kocVar);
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
        g0c g0cVar;
        String i2;
        boolean z;
        k2d k2dVar;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        k2d k2dVar2 = this.y;
        ImageReceiver imageReceiver = this.n;
        int i3 = this.Q;
        sd0 sd0Var = this.r;
        TLRPC.FileLocation fileLocation3 = null;
        if (k2dVar2 != null) {
            sd0Var.p(k2dVar2);
            if (faf.B(this.y)) {
                sd0Var.f(12);
                imageReceiver.b0(null, null, sd0Var, null, null, 0);
            } else if (this.O) {
                sd0Var.f(1);
                imageReceiver.b0(null, null, sd0Var, null, null, 0);
            } else {
                k2d k2dVar3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.Y(au5.m(i3, 1, k2dVar3), "50_50", au5.m(t9f.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = sd0Var;
                fileLocation = fileLocation3;
                imageReceiver.Y(au5.m(i3, 1, k2dVar3), "50_50", au5.m(t9f.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            bxb bxbVar = this.H;
            if (bxbVar != null) {
                TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (bxbVar.monoforum) {
                            sd0Var.o(bxbVar);
                            imageReceiver.Y(au5.m(i3, 1, this.H), "50_50", au5.m(t9f.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            lt4.o(i3, bxbVar, sd0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = sd0Var;
                fileLocation = fileLocation3;
                if (bxbVar.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                gx2 gx2Var = this.J;
                if (gx2Var != null) {
                    sd0Var.j(0L, gx2Var.i, gx2Var.j, null);
                    imageReceiver.b0(null, null, sd0Var, null, null, 0);
                } else {
                    sd0Var.j(0L, null, null, null);
                    imageReceiver.b0(null, null, sd0Var, null, null, 0);
                }
            }
        }
        if (qe2.Y(this.H)) {
            int M2 = nm.M(46.0f);
            Rect rect = su3.a;
            M = (M2 * 20) / 72;
        } else {
            bxb bxbVar2 = this.H;
            if (bxbVar2 == null || !bxbVar2.monoforum) {
                M = nm.M(this.R0 ? 10.0f : (bxbVar2 == null || !bxbVar2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.o0(M);
        if (i != 0) {
            int i4 = mk7.A5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.H == null)) && ((fileLocation2 = this.N) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
            if (!z2 && (i & 4) != 0 && (k2dVar = this.y) != null) {
                h3d h3dVar = k2dVar.status;
                if ((h3dVar != null ? h3dVar.expires : 0) != this.M) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                k2d k2dVar4 = this.y;
                if (k2dVar4 == null) {
                    bxb bxbVar3 = this.H;
                    if (bxbVar3 != null) {
                        z = bxbVar3.verified;
                    }
                } else {
                    z = k2dVar4.verified;
                }
                y(z, k2dVar4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    bxb bxbVar4 = this.H;
                    i2 = bxbVar4.monoforum ? lt4.i(i3, bxbVar4, false) : bxbVar4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (g0cVar = (g0c) mk7.w1(i3).W.f(this.K)) == null || mk7.w1(i3).X0(g0cVar) == this.h0) ? z2 : true)) {
                return;
            }
        }
        k2d k2dVar5 = this.y;
        if (k2dVar5 != null) {
            h3d h3dVar2 = k2dVar5.status;
            if (h3dVar2 != null) {
                this.M = h3dVar2.expires;
            } else {
                this.M = 0;
            }
            this.L = this.y.first_name + this.y.last_name;
        } else {
            bxb bxbVar5 = this.H;
            if (bxbVar5 != null) {
                this.L = bxbVar5.monoforum ? lt4.i(i3, bxbVar5, false) : bxbVar5.title;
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

    public final void y(boolean z, k2d k2dVar, bxb bxbVar, boolean z2) {
        boolean z3 = fj6.a0;
        an anVar = this.x0;
        anVar.a = z3;
        int i = this.Q;
        ule uleVar = this.w;
        if (k2dVar == null || this.I != null || this.O || !mk7.w1(i).v2(k2dVar.id)) {
            if (this.L0) {
                if (z) {
                    anVar.g(new wo2(yle.c1, yle.g1, 0, 0), z2);
                    anVar.k(null);
                } else if (k2dVar != null && !this.O && gj3.f(k2dVar.emoji_status) != 0) {
                    anVar.j(gj3.f(k2dVar.emoji_status), z2);
                    anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
                }
            }
            if (!this.L0 || bxbVar == null || this.O || gj3.f(bxbVar.emoji_status) == 0) {
                if (this.L0 && k2dVar != null && !this.O) {
                    mk7.w1(i);
                    if (mk7.J2(k2dVar)) {
                        anVar.g(hv8.d().e, z2);
                        anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
                    }
                }
                anVar.g(null, z2);
                anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
            } else {
                anVar.j(gj3.f(bxbVar.emoji_status), z2);
                anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
            }
        } else {
            anVar.g(null, z2);
            anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
        }
        long c = k2dVar != null ? gj3.c(k2dVar) : bxbVar != null ? gj3.c(bxbVar) : 0L;
        an anVar2 = this.w0;
        if (c == 0 || this.O) {
            anVar2.g(null, z2);
        } else {
            anVar2.j(c, z2);
        }
        anVar2.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
    }
}

// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class lc0 extends FrameLayout {
    public float E;
    public float F;
    public final /* synthetic */ mc0 G;
    public long a;
    public TLRPC.Document b;
    public final kc0 c;
    public final z45 d;
    public final z45 e;
    public float f;
    public hc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final um s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc0(mc0 mc0Var, Activity activity) {
        super(activity);
        this.G = mc0Var;
        this.d = new z45();
        this.e = new z45();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new um(200L, this, k63.g);
        this.x = -1.0f;
        kc0 kc0Var = new kc0((byte) 0, activity, this);
        this.c = kc0Var;
        kc0Var.getImageReceiver().N(1);
        kc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(kc0Var, sye.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float T1 = pl.T1(f3, 0.0f, f5);
        RectF rectF = pl.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, T1, T1, paint);
    }

    public final void b(hc0 hc0Var, boolean z) {
        hc0 hc0Var2 = this.h;
        if (hc0Var2 != null) {
            this.e.d(hc0Var2.c, hc0Var2.d, hc0Var2.e, hc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = hc0Var;
        this.n = z;
        es7.e().k(es7.u4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lc0 lc0Var;
        Canvas canvas2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        mc0 mc0Var = this.G;
        float measuredWidth = mc0Var.V ? getMeasuredWidth() * 0.3f : pl.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        um umVar = this.s;
        umVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            umVar.e(true, f2);
        }
        float T1 = pl.T1(measuredWidth, getMeasuredWidth() / 2.0f, umVar.c);
        this.y = T1;
        this.y = pl.T1(T1, pl.M(21.0f), mc0Var.O);
        this.E = pl.T1(this.E, (getMeasuredWidth() - pl.M(12.0f)) - pl.M(21.0f), mc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((mc0Var.d - mc0Var.c) / 2.0f) * mc0Var.F) + getMeasuredHeight());
        hc0 hc0Var = this.h;
        if (hc0Var != null) {
            int i = hc0Var.c;
            int i2 = hc0Var.d;
            int i3 = hc0Var.e;
            int i4 = hc0Var.f;
            z45 z45Var = this.d;
            z45Var.d(i, i2, i3, i4);
            Paint paint = z45Var.c;
            float f3 = this.E;
            float f4 = this.y;
            float f5 = this.F;
            z45Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.E;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.F;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                z45 z45Var2 = this.e;
                z45Var2.b(f8, f10, f11, f12);
                Paint paint2 = z45Var2.c;
                paint2.setAlpha(es7.d4);
                lc0Var = this;
                lc0Var.a(canvas, this.E, this.F, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (lc0Var.f * 255.0f));
                lc0Var.a(canvas, lc0Var.E, lc0Var.F, measuredWidth, lc0Var.y, paint);
                float f13 = lc0Var.f + 0.064f;
                lc0Var.f = f13;
                if (f13 > 1.0f) {
                    lc0Var.f = 1.0f;
                }
                lc0Var.invalidate();
                canvas2 = canvas;
            } else {
                lc0Var = this;
                paint.setAlpha(es7.d4);
                canvas2 = canvas;
                lc0Var.a(canvas2, lc0Var.E, lc0Var.F, measuredWidth, lc0Var.y, paint);
            }
        } else {
            lc0Var = this;
            canvas2 = canvas;
        }
        float T12 = pl.T1(pl.W1(umVar.c, mc0Var.V ? (int) ((measuredWidth * 2.0f) * 0.7f) : pl.M(70.0f), (int) (lc0Var.getMeasuredWidth() * 0.7f)), (int) (pl.M(42.0f) * 0.7f), mc0Var.O) / 2.0f;
        kc0 kc0Var = lc0Var.c;
        em emVar = kc0Var.e;
        if (emVar == null) {
            ImageReceiver imageReceiver = kc0Var.a;
            float f14 = lc0Var.E - T12;
            float f15 = lc0Var.F - T12;
            float f16 = T12 * 2.0f;
            imageReceiver.i0(f14, f15, f16, f16);
            kc0Var.a.q0((int) (f16 * 0.13f));
            kc0Var.a.h(canvas2, null);
            return;
        }
        vl vlVar = emVar.k;
        if (vlVar != null) {
            vlVar.q0((int) (2.0f * T12 * 0.13f));
        }
        em emVar2 = kc0Var.e;
        float f17 = lc0Var.E;
        float f18 = lc0Var.F;
        emVar2.setBounds((int) (f17 - T12), (int) (f18 - T12), (int) (f17 + T12), (int) (f18 + T12));
        kc0Var.e.setColorFilter(lc0Var.r);
        kc0Var.e.draw(canvas2);
    }

    public long getDuration() {
        kc0 kc0Var = this.c;
        ImageReceiver imageReceiver = kc0Var.getImageReceiver();
        em emVar = kc0Var.e;
        if (emVar != null) {
            imageReceiver = emVar.k;
        }
        if (imageReceiver == null || imageReceiver.y() == null) {
            return 5000L;
        }
        return imageReceiver.y().n();
    }

    public ImageReceiver getImageReceiver() {
        kc0 kc0Var = this.c;
        ImageReceiver imageReceiver = kc0Var.getImageReceiver();
        em emVar = kc0Var.e;
        if (emVar == null) {
            return imageReceiver;
        }
        vl vlVar = emVar.k;
        emVar.setColorFilter(this.r);
        return vlVar;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.G.fragmentView.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.G.V) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        vl vlVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            kc0 kc0Var = this.c;
            em emVar = kc0Var.e;
            if (emVar != null && (vlVar = emVar.k) != null) {
                vlVar.w0(false);
            }
            kc0Var.a.w0(false);
        }
        es7.e().k(es7.u4, new Object[0]);
        invalidate();
    }
}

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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kd0 extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public gd0 R;
    public final /* synthetic */ ld0 S;
    public long a;
    public TLRPC.Document b;
    public final jd0 c;
    public final g65 d;
    public final g65 e;
    public float f;
    public gd0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final un s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd0(ld0 ld0Var, Activity activity) {
        super(activity);
        this.S = ld0Var;
        this.d = new g65();
        this.e = new g65();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new un(200L, this, t43.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        jd0 jd0Var = new jd0((byte) 0, activity, this);
        this.c = jd0Var;
        jd0Var.getImageReceiver().M(1);
        jd0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(jd0Var, g2i.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float V1 = pm.V1(f3, 0.0f, f5);
        RectF rectF = pm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, V1, V1, paint);
    }

    public final void b(gd0 gd0Var, boolean z) {
        gd0 gd0Var2 = this.h;
        if (gd0Var2 != null) {
            this.e.d(gd0Var2.c, gd0Var2.d, gd0Var2.e, gd0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = gd0Var;
        this.n = z;
        ws7.e().k(ws7.A4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kd0 kd0Var;
        Canvas canvas2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        ld0 ld0Var = this.S;
        float measuredWidth = ld0Var.W ? getMeasuredWidth() * 0.3f : pm.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        un unVar = this.s;
        unVar.f(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            unVar.f(true, f2);
        }
        float V1 = pm.V1(measuredWidth, getMeasuredWidth() / 2.0f, unVar.c);
        this.y = V1;
        this.y = pm.V1(V1, pm.M(21.0f), ld0Var.Q);
        this.H = pm.V1(this.H, (getMeasuredWidth() - pm.M(12.0f)) - pm.M(21.0f), ld0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((ld0Var.d - ld0Var.c) / 2.0f) * ld0Var.I) + getMeasuredHeight());
        gd0 gd0Var = this.h;
        if (gd0Var != null) {
            int i = gd0Var.c;
            int i2 = gd0Var.d;
            int i3 = gd0Var.e;
            int i4 = gd0Var.f;
            g65 g65Var = this.d;
            g65Var.d(i, i2, i3, i4);
            Paint paint = g65Var.c;
            float f3 = this.H;
            float f4 = this.y;
            float f5 = this.I;
            g65Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.H;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.I;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                g65 g65Var2 = this.e;
                g65Var2.b(f8, f10, f11, f12);
                Paint paint2 = g65Var2.c;
                paint2.setAlpha(ws7.d4);
                kd0Var = this;
                kd0Var.a(canvas, this.H, this.I, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (kd0Var.f * 255.0f));
                kd0Var.a(canvas, kd0Var.H, kd0Var.I, measuredWidth, kd0Var.y, paint);
                float f13 = kd0Var.f + 0.064f;
                kd0Var.f = f13;
                if (f13 > 1.0f) {
                    kd0Var.f = 1.0f;
                }
                kd0Var.invalidate();
                canvas2 = canvas;
            } else {
                kd0Var = this;
                paint.setAlpha(ws7.d4);
                canvas2 = canvas;
                kd0Var.a(canvas2, kd0Var.H, kd0Var.I, measuredWidth, kd0Var.y, paint);
            }
        } else {
            kd0Var = this;
            canvas2 = canvas;
        }
        float V12 = pm.V1(pm.Y1(unVar.c, ld0Var.W ? (int) ((measuredWidth * 2.0f) * 0.7f) : pm.M(70.0f), (int) (kd0Var.getMeasuredWidth() * 0.7f)), (int) (pm.M(42.0f) * 0.7f), ld0Var.Q) / 2.0f;
        jd0 jd0Var = kd0Var.c;
        en enVar = jd0Var.e;
        if (enVar == null) {
            ImageReceiver imageReceiver = jd0Var.a;
            float f14 = kd0Var.H - V12;
            float f15 = kd0Var.I - V12;
            float f16 = V12 * 2.0f;
            imageReceiver.g0(f14, f15, f16, f16);
            jd0Var.a.o0((int) (f16 * 0.13f));
            jd0Var.a.g(canvas2);
            return;
        }
        vm vmVar = enVar.k;
        if (vmVar != null) {
            vmVar.o0((int) (2.0f * V12 * 0.13f));
        }
        en enVar2 = jd0Var.e;
        float f17 = kd0Var.H;
        float f18 = kd0Var.I;
        enVar2.setBounds((int) (f17 - V12), (int) (f18 - V12), (int) (f17 + V12), (int) (f18 + V12));
        jd0Var.e.setColorFilter(kd0Var.r);
        jd0Var.e.draw(canvas2);
    }

    public long getDuration() {
        jd0 jd0Var = this.c;
        ImageReceiver imageReceiver = jd0Var.getImageReceiver();
        en enVar = jd0Var.e;
        if (enVar != null) {
            imageReceiver = enVar.k;
        }
        if (imageReceiver == null || imageReceiver.x() == null) {
            return 5000L;
        }
        return imageReceiver.x().n();
    }

    public ImageReceiver getImageReceiver() {
        jd0 jd0Var = this.c;
        ImageReceiver imageReceiver = jd0Var.getImageReceiver();
        en enVar = jd0Var.e;
        if (enVar == null) {
            return imageReceiver;
        }
        vm vmVar = enVar.k;
        enVar.setColorFilter(this.r);
        return vmVar;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.S.fragmentView.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.S.W) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        vm vmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            jd0 jd0Var = this.c;
            en enVar = jd0Var.e;
            if (enVar != null && (vmVar = enVar.k) != null) {
                vmVar.u0(false);
            }
            jd0Var.a.u0(false);
        }
        ws7.e().k(ws7.A4, new Object[0]);
        invalidate();
    }
}

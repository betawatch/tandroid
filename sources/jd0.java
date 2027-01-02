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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jd0 extends FrameLayout {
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
    public fd0 R;
    public final /* synthetic */ kd0 S;
    public long a;
    public dsb b;
    public final id0 c;
    public final k45 d;
    public final k45 e;
    public float f;
    public fd0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final un s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd0(kd0 kd0Var, Activity activity) {
        super(activity);
        this.S = kd0Var;
        this.d = new k45();
        this.e = new k45();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new un(200L, this, q33.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        id0 id0Var = new id0((byte) 0, activity, this);
        this.c = id0Var;
        id0Var.getImageReceiver().M(1);
        id0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(id0Var, f2i.e(70, 70, 17));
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

    public final void b(fd0 fd0Var, boolean z) {
        fd0 fd0Var2 = this.h;
        if (fd0Var2 != null) {
            this.e.d(fd0Var2.c, fd0Var2.d, fd0Var2.e, fd0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = fd0Var;
        this.n = z;
        jq7.e().k(jq7.A4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jd0 jd0Var;
        Canvas canvas2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        kd0 kd0Var = this.S;
        float measuredWidth = kd0Var.W ? getMeasuredWidth() * 0.3f : pm.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        un unVar = this.s;
        unVar.f(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            unVar.f(true, f2);
        }
        float V1 = pm.V1(measuredWidth, getMeasuredWidth() / 2.0f, unVar.c);
        this.y = V1;
        this.y = pm.V1(V1, pm.M(21.0f), kd0Var.Q);
        this.H = pm.V1(this.H, (getMeasuredWidth() - pm.M(12.0f)) - pm.M(21.0f), kd0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((kd0Var.d - kd0Var.c) / 2.0f) * kd0Var.I) + getMeasuredHeight());
        fd0 fd0Var = this.h;
        if (fd0Var != null) {
            int i = fd0Var.c;
            int i2 = fd0Var.d;
            int i3 = fd0Var.e;
            int i4 = fd0Var.f;
            k45 k45Var = this.d;
            k45Var.d(i, i2, i3, i4);
            Paint paint = k45Var.c;
            float f3 = this.H;
            float f4 = this.y;
            float f5 = this.I;
            k45Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.H;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.I;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                k45 k45Var2 = this.e;
                k45Var2.b(f8, f10, f11, f12);
                Paint paint2 = k45Var2.c;
                paint2.setAlpha(jq7.d4);
                jd0Var = this;
                jd0Var.a(canvas, this.H, this.I, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (jd0Var.f * 255.0f));
                jd0Var.a(canvas, jd0Var.H, jd0Var.I, measuredWidth, jd0Var.y, paint);
                float f13 = jd0Var.f + 0.064f;
                jd0Var.f = f13;
                if (f13 > 1.0f) {
                    jd0Var.f = 1.0f;
                }
                jd0Var.invalidate();
                canvas2 = canvas;
            } else {
                jd0Var = this;
                paint.setAlpha(jq7.d4);
                canvas2 = canvas;
                jd0Var.a(canvas2, jd0Var.H, jd0Var.I, measuredWidth, jd0Var.y, paint);
            }
        } else {
            jd0Var = this;
            canvas2 = canvas;
        }
        float V12 = pm.V1(pm.Y1(unVar.c, kd0Var.W ? (int) ((measuredWidth * 2.0f) * 0.7f) : pm.M(70.0f), (int) (jd0Var.getMeasuredWidth() * 0.7f)), (int) (pm.M(42.0f) * 0.7f), kd0Var.Q) / 2.0f;
        id0 id0Var = jd0Var.c;
        en enVar = id0Var.e;
        if (enVar == null) {
            ImageReceiver imageReceiver = id0Var.a;
            float f14 = jd0Var.H - V12;
            float f15 = jd0Var.I - V12;
            float f16 = V12 * 2.0f;
            imageReceiver.g0(f14, f15, f16, f16);
            id0Var.a.o0((int) (f16 * 0.13f));
            id0Var.a.g(canvas2);
            return;
        }
        vm vmVar = enVar.k;
        if (vmVar != null) {
            vmVar.o0((int) (2.0f * V12 * 0.13f));
        }
        en enVar2 = id0Var.e;
        float f17 = jd0Var.H;
        float f18 = jd0Var.I;
        enVar2.setBounds((int) (f17 - V12), (int) (f18 - V12), (int) (f17 + V12), (int) (f18 + V12));
        id0Var.e.setColorFilter(jd0Var.r);
        id0Var.e.draw(canvas2);
    }

    public long getDuration() {
        id0 id0Var = this.c;
        ImageReceiver imageReceiver = id0Var.getImageReceiver();
        en enVar = id0Var.e;
        if (enVar != null) {
            imageReceiver = enVar.k;
        }
        if (imageReceiver == null || imageReceiver.x() == null) {
            return 5000L;
        }
        return imageReceiver.x().n();
    }

    public ImageReceiver getImageReceiver() {
        id0 id0Var = this.c;
        ImageReceiver imageReceiver = id0Var.getImageReceiver();
        en enVar = id0Var.e;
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
            id0 id0Var = this.c;
            en enVar = id0Var.e;
            if (enVar != null && (vmVar = enVar.k) != null) {
                vmVar.u0(false);
            }
            id0Var.a.u0(false);
        }
        jq7.e().k(jq7.A4, new Object[0]);
        invalidate();
    }
}

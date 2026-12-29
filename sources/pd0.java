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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class pd0 extends FrameLayout {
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
    public ld0 R;
    public final /* synthetic */ qd0 S;
    public long a;
    public TLRPC.Document b;
    public final od0 c;
    public final b95 d;
    public final b95 e;
    public float f;
    public ld0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final sn s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd0(qd0 qd0Var, Activity activity) {
        super(activity);
        this.S = qd0Var;
        this.d = new b95();
        this.e = new b95();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new sn(200L, this, i63.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        od0 od0Var = new od0((byte) 0, activity, this);
        this.c = od0Var;
        od0Var.getImageReceiver().M(1);
        od0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(od0Var, euh.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float V1 = nm.V1(f3, 0.0f, f5);
        RectF rectF = nm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, V1, V1, paint);
    }

    public final void b(ld0 ld0Var, boolean z) {
        ld0 ld0Var2 = this.h;
        if (ld0Var2 != null) {
            this.e.d(ld0Var2.c, ld0Var2.d, ld0Var2.e, ld0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = ld0Var;
        this.n = z;
        ex7.e().k(ex7.A4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pd0 pd0Var;
        Canvas canvas2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        qd0 qd0Var = this.S;
        float measuredWidth = qd0Var.W ? getMeasuredWidth() * 0.3f : nm.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        sn snVar = this.s;
        snVar.f(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            snVar.f(true, f2);
        }
        float V1 = nm.V1(measuredWidth, getMeasuredWidth() / 2.0f, snVar.c);
        this.y = V1;
        this.y = nm.V1(V1, nm.M(21.0f), qd0Var.Q);
        this.H = nm.V1(this.H, (getMeasuredWidth() - nm.M(12.0f)) - nm.M(21.0f), qd0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((qd0Var.d - qd0Var.c) / 2.0f) * qd0Var.I) + getMeasuredHeight());
        ld0 ld0Var = this.h;
        if (ld0Var != null) {
            int i = ld0Var.c;
            int i2 = ld0Var.d;
            int i3 = ld0Var.e;
            int i4 = ld0Var.f;
            b95 b95Var = this.d;
            b95Var.d(i, i2, i3, i4);
            Paint paint = b95Var.c;
            float f3 = this.H;
            float f4 = this.y;
            float f5 = this.I;
            b95Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.H;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.I;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                b95 b95Var2 = this.e;
                b95Var2.b(f8, f10, f11, f12);
                Paint paint2 = b95Var2.c;
                paint2.setAlpha(ex7.d4);
                pd0Var = this;
                pd0Var.a(canvas, this.H, this.I, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (pd0Var.f * 255.0f));
                pd0Var.a(canvas, pd0Var.H, pd0Var.I, measuredWidth, pd0Var.y, paint);
                float f13 = pd0Var.f + 0.064f;
                pd0Var.f = f13;
                if (f13 > 1.0f) {
                    pd0Var.f = 1.0f;
                }
                pd0Var.invalidate();
                canvas2 = canvas;
            } else {
                pd0Var = this;
                paint.setAlpha(ex7.d4);
                canvas2 = canvas;
                pd0Var.a(canvas2, pd0Var.H, pd0Var.I, measuredWidth, pd0Var.y, paint);
            }
        } else {
            pd0Var = this;
            canvas2 = canvas;
        }
        float V12 = nm.V1(nm.Y1(snVar.c, qd0Var.W ? (int) ((measuredWidth * 2.0f) * 0.7f) : nm.M(70.0f), (int) (pd0Var.getMeasuredWidth() * 0.7f)), (int) (nm.M(42.0f) * 0.7f), qd0Var.Q) / 2.0f;
        od0 od0Var = pd0Var.c;
        cn cnVar = od0Var.e;
        if (cnVar == null) {
            ImageReceiver imageReceiver = od0Var.a;
            float f14 = pd0Var.H - V12;
            float f15 = pd0Var.I - V12;
            float f16 = V12 * 2.0f;
            imageReceiver.g0(f14, f15, f16, f16);
            od0Var.a.o0((int) (f16 * 0.13f));
            od0Var.a.g(canvas2);
            return;
        }
        tm tmVar = cnVar.k;
        if (tmVar != null) {
            tmVar.o0((int) (2.0f * V12 * 0.13f));
        }
        cn cnVar2 = od0Var.e;
        float f17 = pd0Var.H;
        float f18 = pd0Var.I;
        cnVar2.setBounds((int) (f17 - V12), (int) (f18 - V12), (int) (f17 + V12), (int) (f18 + V12));
        od0Var.e.setColorFilter(pd0Var.r);
        od0Var.e.draw(canvas2);
    }

    public long getDuration() {
        od0 od0Var = this.c;
        ImageReceiver imageReceiver = od0Var.getImageReceiver();
        cn cnVar = od0Var.e;
        if (cnVar != null) {
            imageReceiver = cnVar.k;
        }
        if (imageReceiver == null || imageReceiver.x() == null) {
            return 5000L;
        }
        return imageReceiver.x().n();
    }

    public ImageReceiver getImageReceiver() {
        od0 od0Var = this.c;
        ImageReceiver imageReceiver = od0Var.getImageReceiver();
        cn cnVar = od0Var.e;
        if (cnVar == null) {
            return imageReceiver;
        }
        tm tmVar = cnVar.k;
        cnVar.setColorFilter(this.r);
        return tmVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        tm tmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            od0 od0Var = this.c;
            cn cnVar = od0Var.e;
            if (cnVar != null && (tmVar = cnVar.k) != null) {
                tmVar.u0(false);
            }
            od0Var.a.u0(false);
        }
        ex7.e().k(ex7.A4, new Object[0]);
        invalidate();
    }
}

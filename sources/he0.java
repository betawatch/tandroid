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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class he0 extends FrameLayout {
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
    public de0 R;
    public final /* synthetic */ ie0 S;
    public long a;
    public TLRPC.Document b;
    public final ge0 c;
    public final jd5 d;
    public final jd5 e;
    public float f;
    public de0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final io s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he0(ie0 ie0Var, Activity activity) {
        super(activity);
        this.S = ie0Var;
        this.d = new jd5();
        this.e = new jd5();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new io(200L, this, m93.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        ge0 ge0Var = new ge0((byte) 0, activity, this);
        this.c = ge0Var;
        ge0Var.getImageReceiver().M(1);
        ge0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(ge0Var, mgf.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float V1 = cn.V1(f3, 0.0f, f5);
        RectF rectF = cn.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, V1, V1, paint);
    }

    public final void b(de0 de0Var, boolean z) {
        de0 de0Var2 = this.h;
        if (de0Var2 != null) {
            this.e.d(de0Var2.c, de0Var2.d, de0Var2.e, de0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = de0Var;
        this.n = z;
        j38.e().k(j38.A4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        he0 he0Var;
        Canvas canvas2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        ie0 ie0Var = this.S;
        float measuredWidth = ie0Var.W ? getMeasuredWidth() * 0.3f : cn.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        io ioVar = this.s;
        ioVar.f(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            ioVar.f(true, f2);
        }
        float V1 = cn.V1(measuredWidth, getMeasuredWidth() / 2.0f, ioVar.c);
        this.y = V1;
        this.y = cn.V1(V1, cn.M(21.0f), ie0Var.Q);
        this.H = cn.V1(this.H, (getMeasuredWidth() - cn.M(12.0f)) - cn.M(21.0f), ie0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((ie0Var.d - ie0Var.c) / 2.0f) * ie0Var.I) + getMeasuredHeight());
        de0 de0Var = this.h;
        if (de0Var != null) {
            int i = de0Var.c;
            int i2 = de0Var.d;
            int i3 = de0Var.e;
            int i4 = de0Var.f;
            jd5 jd5Var = this.d;
            jd5Var.d(i, i2, i3, i4);
            Paint paint = jd5Var.c;
            float f3 = this.H;
            float f4 = this.y;
            float f5 = this.I;
            jd5Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.H;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.I;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                jd5 jd5Var2 = this.e;
                jd5Var2.b(f8, f10, f11, f12);
                Paint paint2 = jd5Var2.c;
                paint2.setAlpha(j38.d4);
                he0Var = this;
                he0Var.a(canvas, this.H, this.I, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (he0Var.f * 255.0f));
                he0Var.a(canvas, he0Var.H, he0Var.I, measuredWidth, he0Var.y, paint);
                float f13 = he0Var.f + 0.064f;
                he0Var.f = f13;
                if (f13 > 1.0f) {
                    he0Var.f = 1.0f;
                }
                he0Var.invalidate();
                canvas2 = canvas;
            } else {
                he0Var = this;
                paint.setAlpha(j38.d4);
                canvas2 = canvas;
                he0Var.a(canvas2, he0Var.H, he0Var.I, measuredWidth, he0Var.y, paint);
            }
        } else {
            he0Var = this;
            canvas2 = canvas;
        }
        float V12 = cn.V1(cn.Y1(ioVar.c, ie0Var.W ? (int) ((measuredWidth * 2.0f) * 0.7f) : cn.M(70.0f), (int) (he0Var.getMeasuredWidth() * 0.7f)), (int) (cn.M(42.0f) * 0.7f), ie0Var.Q) / 2.0f;
        ge0 ge0Var = he0Var.c;
        rn rnVar = ge0Var.e;
        if (rnVar == null) {
            ImageReceiver imageReceiver = ge0Var.a;
            float f14 = he0Var.H - V12;
            float f15 = he0Var.I - V12;
            float f16 = V12 * 2.0f;
            imageReceiver.h0(f14, f15, f16, f16);
            ge0Var.a.p0((int) (f16 * 0.13f));
            ge0Var.a.g(canvas2);
            return;
        }
        in inVar = rnVar.k;
        if (inVar != null) {
            inVar.p0((int) (2.0f * V12 * 0.13f));
        }
        rn rnVar2 = ge0Var.e;
        float f17 = he0Var.H;
        float f18 = he0Var.I;
        rnVar2.setBounds((int) (f17 - V12), (int) (f18 - V12), (int) (f17 + V12), (int) (f18 + V12));
        ge0Var.e.setColorFilter(he0Var.r);
        ge0Var.e.draw(canvas2);
    }

    public long getDuration() {
        ge0 ge0Var = this.c;
        ImageReceiver imageReceiver = ge0Var.getImageReceiver();
        rn rnVar = ge0Var.e;
        if (rnVar != null) {
            imageReceiver = rnVar.k;
        }
        if (imageReceiver == null || imageReceiver.x() == null) {
            return 5000L;
        }
        return imageReceiver.x().n();
    }

    public ImageReceiver getImageReceiver() {
        ge0 ge0Var = this.c;
        ImageReceiver imageReceiver = ge0Var.getImageReceiver();
        rn rnVar = ge0Var.e;
        if (rnVar == null) {
            return imageReceiver;
        }
        in inVar = rnVar.k;
        rnVar.setColorFilter(this.r);
        return inVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        in inVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            ge0 ge0Var = this.c;
            rn rnVar = ge0Var.e;
            if (rnVar != null && (inVar = rnVar.k) != null) {
                inVar.v0(false);
            }
            ge0Var.a.v0(false);
        }
        j38.e().k(j38.A4, new Object[0]);
        invalidate();
    }
}

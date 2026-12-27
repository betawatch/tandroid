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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class fe0 extends FrameLayout {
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
    public be0 R;
    public final /* synthetic */ ge0 S;
    public long a;
    public TLRPC.Document b;
    public final ee0 c;
    public final cd5 d;
    public final cd5 e;
    public float f;
    public be0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final go s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe0(ge0 ge0Var, Activity activity) {
        super(activity);
        this.S = ge0Var;
        this.d = new cd5();
        this.e = new cd5();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new go(200L, this, c93.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        ee0 ee0Var = new ee0((byte) 0, activity, this);
        this.c = ee0Var;
        ee0Var.getImageReceiver().M(1);
        ee0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(ee0Var, hyg.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float V1 = an.V1(f3, 0.0f, f5);
        RectF rectF = an.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, V1, V1, paint);
    }

    public final void b(be0 be0Var, boolean z) {
        be0 be0Var2 = this.h;
        if (be0Var2 != null) {
            this.e.d(be0Var2.c, be0Var2.d, be0Var2.e, be0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = be0Var;
        this.n = z;
        q28.e().k(q28.A4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fe0 fe0Var;
        Canvas canvas2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        ge0 ge0Var = this.S;
        float measuredWidth = ge0Var.W ? getMeasuredWidth() * 0.3f : an.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        go goVar = this.s;
        goVar.f(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            goVar.f(true, f2);
        }
        float V1 = an.V1(measuredWidth, getMeasuredWidth() / 2.0f, goVar.c);
        this.y = V1;
        this.y = an.V1(V1, an.M(21.0f), ge0Var.Q);
        this.H = an.V1(this.H, (getMeasuredWidth() - an.M(12.0f)) - an.M(21.0f), ge0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((ge0Var.d - ge0Var.c) / 2.0f) * ge0Var.I) + getMeasuredHeight());
        be0 be0Var = this.h;
        if (be0Var != null) {
            int i = be0Var.c;
            int i2 = be0Var.d;
            int i3 = be0Var.e;
            int i4 = be0Var.f;
            cd5 cd5Var = this.d;
            cd5Var.d(i, i2, i3, i4);
            Paint paint = cd5Var.c;
            float f3 = this.H;
            float f4 = this.y;
            float f5 = this.I;
            cd5Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.H;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.I;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                cd5 cd5Var2 = this.e;
                cd5Var2.b(f8, f10, f11, f12);
                Paint paint2 = cd5Var2.c;
                paint2.setAlpha(q28.d4);
                fe0Var = this;
                fe0Var.a(canvas, this.H, this.I, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (fe0Var.f * 255.0f));
                fe0Var.a(canvas, fe0Var.H, fe0Var.I, measuredWidth, fe0Var.y, paint);
                float f13 = fe0Var.f + 0.064f;
                fe0Var.f = f13;
                if (f13 > 1.0f) {
                    fe0Var.f = 1.0f;
                }
                fe0Var.invalidate();
                canvas2 = canvas;
            } else {
                fe0Var = this;
                paint.setAlpha(q28.d4);
                canvas2 = canvas;
                fe0Var.a(canvas2, fe0Var.H, fe0Var.I, measuredWidth, fe0Var.y, paint);
            }
        } else {
            fe0Var = this;
            canvas2 = canvas;
        }
        float V12 = an.V1(an.Y1(goVar.c, ge0Var.W ? (int) ((measuredWidth * 2.0f) * 0.7f) : an.M(70.0f), (int) (fe0Var.getMeasuredWidth() * 0.7f)), (int) (an.M(42.0f) * 0.7f), ge0Var.Q) / 2.0f;
        ee0 ee0Var = fe0Var.c;
        pn pnVar = ee0Var.e;
        if (pnVar == null) {
            ImageReceiver imageReceiver = ee0Var.a;
            float f14 = fe0Var.H - V12;
            float f15 = fe0Var.I - V12;
            float f16 = V12 * 2.0f;
            imageReceiver.h0(f14, f15, f16, f16);
            ee0Var.a.p0((int) (f16 * 0.13f));
            ee0Var.a.g(canvas2);
            return;
        }
        gn gnVar = pnVar.k;
        if (gnVar != null) {
            gnVar.p0((int) (2.0f * V12 * 0.13f));
        }
        pn pnVar2 = ee0Var.e;
        float f17 = fe0Var.H;
        float f18 = fe0Var.I;
        pnVar2.setBounds((int) (f17 - V12), (int) (f18 - V12), (int) (f17 + V12), (int) (f18 + V12));
        ee0Var.e.setColorFilter(fe0Var.r);
        ee0Var.e.draw(canvas2);
    }

    public long getDuration() {
        ee0 ee0Var = this.c;
        ImageReceiver imageReceiver = ee0Var.getImageReceiver();
        pn pnVar = ee0Var.e;
        if (pnVar != null) {
            imageReceiver = pnVar.k;
        }
        if (imageReceiver == null || imageReceiver.x() == null) {
            return 5000L;
        }
        return imageReceiver.x().n();
    }

    public ImageReceiver getImageReceiver() {
        ee0 ee0Var = this.c;
        ImageReceiver imageReceiver = ee0Var.getImageReceiver();
        pn pnVar = ee0Var.e;
        if (pnVar == null) {
            return imageReceiver;
        }
        gn gnVar = pnVar.k;
        pnVar.setColorFilter(this.r);
        return gnVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        gn gnVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            ee0 ee0Var = this.c;
            pn pnVar = ee0Var.e;
            if (pnVar != null && (gnVar = pnVar.k) != null) {
                gnVar.v0(false);
            }
            ee0Var.a.v0(false);
        }
        q28.e().k(q28.A4, new Object[0]);
        invalidate();
    }
}

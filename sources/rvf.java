// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rvf extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final isf L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final fxf[] a;
    public final fxf[] b;
    public ValueAnimator c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public rvf(Activity activity, w8d w8dVar, isf isfVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = a3i.e(512);
        this.O = e;
        this.L = isfVar;
        if (e) {
            this.a = new fxf[]{new fxf(w8dVar, this, pm.M(32.0f)), new fxf(w8dVar, this, pm.M(28.0f)), new fxf(w8dVar, this, pm.M(35.0f)), new fxf(w8dVar, this, pm.M(28.0f)), new fxf(w8dVar, this, pm.M(26.0f))};
            this.b = new fxf[]{new fxf(w8dVar, this, pm.M(32.0f)), new fxf(w8dVar, this, pm.M(28.0f)), new fxf(w8dVar, this, pm.M(35.0f)), new fxf(w8dVar, this, pm.M(28.0f)), new fxf(w8dVar, this, pm.M(26.0f))};
            isfVar.a(this);
            setLayerType(2, null);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.O) {
            for (fxf fxfVar : this.a) {
                cn cnVar = fxfVar.a;
                if (cnVar != null) {
                    cnVar.a();
                    ValueAnimator valueAnimator = fxfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (fxf fxfVar2 : this.b) {
                cn cnVar2 = fxfVar2.a;
                if (cnVar2 != null) {
                    cnVar2.a();
                    ValueAnimator valueAnimator2 = fxfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.O) {
            for (fxf fxfVar : this.a) {
                cn cnVar = fxfVar.a;
                if (cnVar != null) {
                    ValueAnimator valueAnimator = fxfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fxfVar.b = null;
                    }
                    cnVar.b();
                }
            }
            for (fxf fxfVar2 : this.b) {
                cn cnVar2 = fxfVar2.a;
                if (cnVar2 != null) {
                    ValueAnimator valueAnimator2 = fxfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        fxfVar2.b = null;
                    }
                    cnVar2.b();
                }
            }
            ValueAnimator valueAnimator3 = this.c;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.O || this.K) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        Rect rect = this.N;
        rect.set(0, 0, width, height);
        float x = getX();
        float y = getY();
        isf isfVar = this.L;
        isfVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        fxf[] fxfVarArr = this.a;
        fxfVarArr[0].b((measuredWidth - pm.M(120.0f)) - this.d, pm.M(120.0f) - this.r);
        fxfVarArr[1].b((measuredWidth - pm.M(180.0f)) - this.e, pm.M(150.0f) - this.s);
        fxfVarArr[2].b((measuredWidth - pm.M(150.0f)) - this.f, pm.M(185.0f) - this.w);
        fxfVarArr[3].b((measuredWidth - pm.M(176.0f)) - this.h, pm.M(240.0f) - this.x);
        fxfVarArr[4].b((measuredWidth - pm.M(130.0f)) - this.n, pm.M(265.0f) - this.y);
        for (fxf fxfVar : fxfVarArr) {
            fxfVar.a(canvas);
        }
        fxf[] fxfVarArr2 = this.b;
        fxfVarArr2[0].b(pm.M(50.0f) + measuredWidth + this.d, pm.M(120.0f) - this.r);
        fxfVarArr2[1].b(pm.M(110.0f) + measuredWidth + this.e, pm.M(150.0f) - this.s);
        fxfVarArr2[2].b(pm.M(80.0f) + measuredWidth + this.f, pm.M(185.0f) - this.w);
        fxfVarArr2[3].b(pm.M(106.0f) + measuredWidth + this.h, pm.M(240.0f) - this.x);
        fxfVarArr2[4].b(pm.M(60.0f) + measuredWidth + this.n, pm.M(265.0f) - this.y);
        for (fxf fxfVar2 : fxfVarArr2) {
            fxfVar2.a(canvas);
        }
        int alpha = isfVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(jq7.d4);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        isfVar.b().setAlpha(jq7.d4);
        canvas.drawRect(rect, isfVar.b());
        isfVar.b().setAlpha(alpha);
        if (isfVar.e) {
            int alpha2 = ((Paint) isfVar.d.a).getAlpha();
            ((Paint) isfVar.d.a).setAlpha(jq7.d4);
            canvas.drawRect(rect, (Paint) isfVar.d.a);
            ((Paint) isfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (fxf fxfVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                fxfVar.o = measuredWidth;
                fxfVar.k.invalidate();
            }
            for (fxf fxfVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                fxfVar2.o = measuredWidth2;
                fxfVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}

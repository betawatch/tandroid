// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ure extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final foe L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final kte[] a;
    public final kte[] b;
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

    public ure(Activity activity, TLRPC.User user, foe foeVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = gl6.e(512);
        this.O = e;
        this.L = foeVar;
        if (e) {
            this.a = new kte[]{new kte(user, this, an.M(32.0f)), new kte(user, this, an.M(28.0f)), new kte(user, this, an.M(35.0f)), new kte(user, this, an.M(28.0f)), new kte(user, this, an.M(26.0f))};
            this.b = new kte[]{new kte(user, this, an.M(32.0f)), new kte(user, this, an.M(28.0f)), new kte(user, this, an.M(35.0f)), new kte(user, this, an.M(28.0f)), new kte(user, this, an.M(26.0f))};
            foeVar.a(this);
            setLayerType(2, null);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.O) {
            for (kte kteVar : this.a) {
                nn nnVar = kteVar.a;
                if (nnVar != null) {
                    nnVar.a();
                    ValueAnimator valueAnimator = kteVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (kte kteVar2 : this.b) {
                nn nnVar2 = kteVar2.a;
                if (nnVar2 != null) {
                    nnVar2.a();
                    ValueAnimator valueAnimator2 = kteVar2.b;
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
            for (kte kteVar : this.a) {
                nn nnVar = kteVar.a;
                if (nnVar != null) {
                    ValueAnimator valueAnimator = kteVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        kteVar.b = null;
                    }
                    nnVar.b();
                }
            }
            for (kte kteVar2 : this.b) {
                nn nnVar2 = kteVar2.a;
                if (nnVar2 != null) {
                    ValueAnimator valueAnimator2 = kteVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        kteVar2.b = null;
                    }
                    nnVar2.b();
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
        foe foeVar = this.L;
        foeVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        kte[] kteVarArr = this.a;
        kteVarArr[0].b((measuredWidth - an.M(120.0f)) - this.d, an.M(120.0f) - this.r);
        kteVarArr[1].b((measuredWidth - an.M(180.0f)) - this.e, an.M(150.0f) - this.s);
        kteVarArr[2].b((measuredWidth - an.M(150.0f)) - this.f, an.M(185.0f) - this.w);
        kteVarArr[3].b((measuredWidth - an.M(176.0f)) - this.h, an.M(240.0f) - this.x);
        kteVarArr[4].b((measuredWidth - an.M(130.0f)) - this.n, an.M(265.0f) - this.y);
        for (kte kteVar : kteVarArr) {
            kteVar.a(canvas);
        }
        kte[] kteVarArr2 = this.b;
        kteVarArr2[0].b(an.M(50.0f) + measuredWidth + this.d, an.M(120.0f) - this.r);
        kteVarArr2[1].b(an.M(110.0f) + measuredWidth + this.e, an.M(150.0f) - this.s);
        kteVarArr2[2].b(an.M(80.0f) + measuredWidth + this.f, an.M(185.0f) - this.w);
        kteVarArr2[3].b(an.M(106.0f) + measuredWidth + this.h, an.M(240.0f) - this.x);
        kteVarArr2[4].b(an.M(60.0f) + measuredWidth + this.n, an.M(265.0f) - this.y);
        for (kte kteVar2 : kteVarArr2) {
            kteVar2.a(canvas);
        }
        int alpha = foeVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(q28.d4);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        foeVar.b().setAlpha(q28.d4);
        canvas.drawRect(rect, foeVar.b());
        foeVar.b().setAlpha(alpha);
        if (foeVar.e) {
            int alpha2 = ((Paint) foeVar.d.a).getAlpha();
            ((Paint) foeVar.d.a).setAlpha(q28.d4);
            canvas.drawRect(rect, (Paint) foeVar.d.a);
            ((Paint) foeVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (kte kteVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                kteVar.o = measuredWidth;
                kteVar.k.invalidate();
            }
            for (kte kteVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                kteVar2.o = measuredWidth2;
                kteVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}

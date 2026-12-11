// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kf8 extends lf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ of8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf8(of8 of8Var, Context context) {
        super(context);
        this.L = of8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // lf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        vt6 vt6Var;
        Drawable drawable;
        int k;
        of8 of8Var = this.L;
        Paint paint = of8Var.K;
        pm pmVar = this.e;
        ImageReceiver imageReceiver = pmVar != null ? pmVar.k : this.a;
        if (imageReceiver == null) {
            return;
        }
        if (this.c == -1 || this.d == -1) {
            imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
            this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
        } else {
            float width = (getWidth() - this.c) / 2;
            int height = getHeight();
            imageReceiver.i0(width, (height - r3) / 2, this.c, this.d);
            ImageReceiver imageReceiver2 = this.b;
            float width2 = (getWidth() - this.c) / 2;
            int height2 = getHeight();
            imageReceiver2.i0(width2, (height2 - r4) / 2, this.c, this.d);
        }
        if (!of8Var.e0) {
            ImageReceiver imageReceiver3 = of8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? of8Var.d0 : 0;
            } else {
                k = vo2.k(jwb.w0(jwb.X9, of8Var.M), of8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (of8Var.P) {
                    this.b.h(canvas2, null);
                    if (of8Var.O == null) {
                        if (of8Var.N == null) {
                            qxa qxaVar = new qxa();
                            of8Var.N = qxaVar;
                            qxaVar.h(vo2.o(-1, 82));
                        }
                        of8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        of8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = of8Var.W;
                Bitmap bitmap = of8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (r63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(of8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = of8Var.V;
                        of8Var.W = xz6.z(min, f2 == null ? 250.0f : f2.floatValue(), of8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (of8Var.O != null) {
                            of8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    of8Var.U = null;
                    of8Var.V = null;
                    invalidate();
                }
                if (of8Var.s) {
                    return;
                }
                mf8 mf8Var = of8Var.a0;
                if ((mf8Var == null || !((n72) ((bf1) mf8Var).b).s) && (vt6Var = of8Var.I) != null && vt6Var.h() && of8Var.I.d()) {
                    if (of8Var.I.i()) {
                        drawable = this.K;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_off).mutate();
                            this.K = drawable;
                        }
                    } else {
                        drawable = this.J;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_on).mutate();
                            this.J = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.L0 + am.M(8.0f)), (int) (imageReceiver.M0 + am.M(8.0f)), (int) (imageReceiver.L0 + am.M(30.0f)), (int) (imageReceiver.M0 + am.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (of8Var.P) {
        }
        f = of8Var.W;
        Bitmap bitmap2 = of8Var.U;
        if (f == 1.0f) {
        }
        if (of8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        of8 of8Var = this.L;
        vt6 vt6Var = of8Var.I;
        of8Var.i(vt6Var != null && vt6Var.M);
    }
}

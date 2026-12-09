// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tf8 extends lf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ xf8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf8(xf8 xf8Var, Context context) {
        super(context);
        this.L = xf8Var;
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
        hu6 hu6Var;
        Drawable drawable;
        int k;
        xf8 xf8Var = this.L;
        Paint paint = xf8Var.K;
        qm qmVar = this.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : this.a;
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
        if (!xf8Var.e0) {
            ImageReceiver imageReceiver3 = xf8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? xf8Var.d0 : 0;
            } else {
                k = vo2.k(nwb.w0(nwb.X9, xf8Var.M), xf8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (xf8Var.P) {
                    this.b.h(canvas2, null);
                    if (xf8Var.O == null) {
                        if (xf8Var.N == null) {
                            wxa wxaVar = new wxa();
                            xf8Var.N = wxaVar;
                            wxaVar.h(vo2.o(-1, 82));
                        }
                        xf8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        xf8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = xf8Var.W;
                Bitmap bitmap = xf8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (t63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(xf8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = xf8Var.V;
                        xf8Var.W = j07.z(min, f2 == null ? 250.0f : f2.floatValue(), xf8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (xf8Var.O != null) {
                            xf8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    xf8Var.U = null;
                    xf8Var.V = null;
                    invalidate();
                }
                if (xf8Var.s) {
                    return;
                }
                vf8 vf8Var = xf8Var.a0;
                if ((vf8Var == null || !((q72) ((cf1) vf8Var).b).s) && (hu6Var = xf8Var.I) != null && hu6Var.h() && xf8Var.I.d()) {
                    if (xf8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + bm.M(8.0f)), (int) (imageReceiver.M0 + bm.M(8.0f)), (int) (imageReceiver.L0 + bm.M(30.0f)), (int) (imageReceiver.M0 + bm.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (xf8Var.P) {
        }
        f = xf8Var.W;
        Bitmap bitmap2 = xf8Var.U;
        if (f == 1.0f) {
        }
        if (xf8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xf8 xf8Var = this.L;
        hu6 hu6Var = xf8Var.I;
        xf8Var.i(hu6Var != null && hu6Var.M);
    }
}

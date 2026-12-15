// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ wg8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg8(wg8 wg8Var, Context context) {
        super(context);
        this.L = wg8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // mf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        wu6 wu6Var;
        Drawable drawable;
        int k;
        wg8 wg8Var = this.L;
        Paint paint = wg8Var.M;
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
        if (!wg8Var.k0) {
            ImageReceiver imageReceiver3 = wg8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? wg8Var.j0 : 0;
            } else {
                k = hp2.k(gyb.u0(gyb.R9, wg8Var.O), wg8Var.j0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (wg8Var.R) {
                    this.b.h(canvas2, null);
                    if (wg8Var.Q == null) {
                        if (wg8Var.P == null) {
                            fza fzaVar = new fza();
                            wg8Var.P = fzaVar;
                            fzaVar.h(hp2.o(-1, 82));
                        }
                        wg8Var.P.setBounds(0, 0, getWidth(), getHeight());
                        wg8Var.P.draw(canvas2);
                    }
                    invalidate();
                }
                f = wg8Var.f0;
                Bitmap bitmap = wg8Var.W;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (f73.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(wg8Var.W, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = wg8Var.a0;
                        wg8Var.f0 = g37.w(min, f2 == null ? 250.0f : f2.floatValue(), wg8Var.f0, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (wg8Var.Q != null) {
                            wg8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    wg8Var.W = null;
                    wg8Var.a0 = null;
                    invalidate();
                }
                if (wg8Var.s) {
                    return;
                }
                ug8 ug8Var = wg8Var.g0;
                if ((ug8Var == null || !((n72) ((ff1) ug8Var).b).w) && (wu6Var = wg8Var.K) != null && wu6Var.h() && wg8Var.K.d()) {
                    if (wg8Var.K.i()) {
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
        if (wg8Var.R) {
        }
        f = wg8Var.f0;
        Bitmap bitmap2 = wg8Var.W;
        if (f == 1.0f) {
        }
        if (wg8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        wg8 wg8Var = this.L;
        wu6 wu6Var = wg8Var.K;
        wg8Var.l(wu6Var != null && wu6Var.M);
    }
}

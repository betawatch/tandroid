// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ tg8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg8(tg8 tg8Var, Context context) {
        super(context);
        this.L = tg8Var;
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
        tu6 tu6Var;
        Drawable drawable;
        int k;
        tg8 tg8Var = this.L;
        Paint paint = tg8Var.M;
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
        if (!tg8Var.k0) {
            ImageReceiver imageReceiver3 = tg8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? tg8Var.j0 : 0;
            } else {
                k = hp2.k(cyb.u0(cyb.R9, tg8Var.O), tg8Var.j0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (tg8Var.R) {
                    this.b.h(canvas2, null);
                    if (tg8Var.Q == null) {
                        if (tg8Var.P == null) {
                            cza czaVar = new cza();
                            tg8Var.P = czaVar;
                            czaVar.h(hp2.o(-1, 82));
                        }
                        tg8Var.P.setBounds(0, 0, getWidth(), getHeight());
                        tg8Var.P.draw(canvas2);
                    }
                    invalidate();
                }
                f = tg8Var.f0;
                Bitmap bitmap = tg8Var.W;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (f73.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(tg8Var.W, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = tg8Var.a0;
                        tg8Var.f0 = d37.w(min, f2 == null ? 250.0f : f2.floatValue(), tg8Var.f0, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (tg8Var.Q != null) {
                            tg8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    tg8Var.W = null;
                    tg8Var.a0 = null;
                    invalidate();
                }
                if (tg8Var.s) {
                    return;
                }
                rg8 rg8Var = tg8Var.g0;
                if ((rg8Var == null || !((n72) ((ff1) rg8Var).b).w) && (tu6Var = tg8Var.K) != null && tu6Var.h() && tg8Var.K.d()) {
                    if (tg8Var.K.i()) {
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
        if (tg8Var.R) {
        }
        f = tg8Var.f0;
        Bitmap bitmap2 = tg8Var.W;
        if (f == 1.0f) {
        }
        if (tg8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        tg8 tg8Var = this.L;
        tu6 tu6Var = tg8Var.K;
        tg8Var.l(tu6Var != null && tu6Var.M);
    }
}

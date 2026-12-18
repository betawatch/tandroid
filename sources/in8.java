// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class in8 extends xf0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ mn8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in8(mn8 mn8Var, Context context) {
        super(context);
        this.O = mn8Var;
        this.K = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // xf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        p07 p07Var;
        Drawable drawable;
        int k;
        mn8 mn8Var = this.O;
        Paint paint = mn8Var.P;
        rm rmVar = this.e;
        ImageReceiver imageReceiver = rmVar != null ? rmVar.k : this.a;
        if (imageReceiver == null) {
            return;
        }
        if (this.c == -1 || this.d == -1) {
            imageReceiver.h0(0.0f, 0.0f, getWidth(), getHeight());
            this.b.h0(0.0f, 0.0f, getWidth(), getHeight());
        } else {
            float width = (getWidth() - this.c) / 2;
            int height = getHeight();
            imageReceiver.h0(width, (height - r3) / 2, this.c, this.d);
            ImageReceiver imageReceiver2 = this.b;
            float width2 = (getWidth() - this.c) / 2;
            int height2 = getHeight();
            imageReceiver2.h0(width2, (height2 - r4) / 2, this.c, this.d);
        }
        if (!mn8Var.n0) {
            ImageReceiver imageReceiver3 = mn8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                k = (m == null || m.hasAlpha()) ? mn8Var.m0 : 0;
            } else {
                k = lq2.k(j6c.u0(j6c.R9, mn8Var.R), mn8Var.m0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (mn8Var.U) {
                    this.b.g(canvas2);
                    if (mn8Var.T == null) {
                        if (mn8Var.S == null) {
                            b7b b7bVar = new b7b();
                            mn8Var.S = b7bVar;
                            b7bVar.h(lq2.o(-1, 82));
                        }
                        mn8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        mn8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = mn8Var.i0;
                Bitmap bitmap = mn8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (i83.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(mn8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = mn8Var.d0;
                        mn8Var.i0 = ny6.A(min, f2 == null ? 250.0f : f2.floatValue(), mn8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (mn8Var.T != null) {
                            mn8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    mn8Var.c0 = null;
                    mn8Var.d0 = null;
                    invalidate();
                }
                if (mn8Var.s) {
                    return;
                }
                kn8 kn8Var = mn8Var.j0;
                if ((kn8Var == null || !((q82) ((wf1) kn8Var).b).w) && (p07Var = mn8Var.N) != null && p07Var.h() && mn8Var.N.d()) {
                    if (mn8Var.N.i()) {
                        drawable = this.N;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_off).mutate();
                            this.N = drawable;
                        }
                    } else {
                        drawable = this.M;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_on).mutate();
                            this.M = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.O0 + cm.M(8.0f)), (int) (imageReceiver.P0 + cm.M(8.0f)), (int) (imageReceiver.O0 + cm.M(30.0f)), (int) (imageReceiver.P0 + cm.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.g(canvas2);
        if (mn8Var.U) {
        }
        f = mn8Var.i0;
        Bitmap bitmap2 = mn8Var.c0;
        if (f == 1.0f) {
        }
        if (mn8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mn8 mn8Var = this.O;
        p07 p07Var = mn8Var.N;
        mn8Var.l(p07Var != null && p07Var.M);
    }
}

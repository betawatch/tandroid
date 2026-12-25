// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class un8 extends yg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ yn8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un8(yn8 yn8Var, Context context) {
        super(context);
        this.O = yn8Var;
        this.K = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // yg0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        l17 l17Var;
        Drawable drawable;
        int l;
        yn8 yn8Var = this.O;
        Paint paint = yn8Var.P;
        rn rnVar = this.e;
        ImageReceiver imageReceiver = rnVar != null ? rnVar.k : this.a;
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
        if (!yn8Var.n0) {
            ImageReceiver imageReceiver3 = yn8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? yn8Var.m0 : 0;
            } else {
                l = mr2.l(d7c.u0(d7c.R9, yn8Var.R), yn8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (yn8Var.U) {
                    this.b.g(canvas2);
                    if (yn8Var.T == null) {
                        if (yn8Var.S == null) {
                            z7b z7bVar = new z7b();
                            yn8Var.S = z7bVar;
                            z7bVar.h(mr2.p(-1, 82));
                        }
                        yn8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        yn8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = yn8Var.i0;
                Bitmap bitmap = yn8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (k93.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(yn8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = yn8Var.d0;
                        yn8Var.i0 = jz6.A(min, f2 == null ? 250.0f : f2.floatValue(), yn8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (yn8Var.T != null) {
                            yn8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    yn8Var.c0 = null;
                    yn8Var.d0 = null;
                    invalidate();
                }
                if (yn8Var.s) {
                    return;
                }
                wn8 wn8Var = yn8Var.j0;
                if ((wn8Var == null || !((l92) ((ye1) wn8Var).b).w) && (l17Var = yn8Var.N) != null && l17Var.h() && yn8Var.N.d()) {
                    if (yn8Var.N.i()) {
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
                    drawable.setBounds((int) (imageReceiver.O0 + cn.M(8.0f)), (int) (imageReceiver.P0 + cn.M(8.0f)), (int) (imageReceiver.O0 + cn.M(30.0f)), (int) (imageReceiver.P0 + cn.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.g(canvas2);
        if (yn8Var.U) {
        }
        f = yn8Var.i0;
        Bitmap bitmap2 = yn8Var.c0;
        if (f == 1.0f) {
        }
        if (yn8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yn8 yn8Var = this.O;
        l17 l17Var = yn8Var.N;
        yn8Var.l(l17Var != null && l17Var.M);
    }
}

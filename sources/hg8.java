// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hg8 extends cg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ lg8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg8(lg8 lg8Var, Context context) {
        super(context);
        this.O = lg8Var;
        this.K = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // cg0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        uu6 uu6Var;
        Drawable drawable;
        int l;
        lg8 lg8Var = this.O;
        Paint paint = lg8Var.P;
        cn cnVar = this.e;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : this.a;
        if (imageReceiver == null) {
            return;
        }
        if (this.c == -1 || this.d == -1) {
            imageReceiver.g0(0.0f, 0.0f, getWidth(), getHeight());
            this.b.g0(0.0f, 0.0f, getWidth(), getHeight());
        } else {
            float width = (getWidth() - this.c) / 2;
            int height = getHeight();
            imageReceiver.g0(width, (height - r3) / 2, this.c, this.d);
            ImageReceiver imageReceiver2 = this.b;
            float width2 = (getWidth() - this.c) / 2;
            int height2 = getHeight();
            imageReceiver2.g0(width2, (height2 - r4) / 2, this.c, this.d);
        }
        if (!lg8Var.n0) {
            ImageReceiver imageReceiver3 = lg8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? lg8Var.m0 : 0;
            } else {
                l = ro2.l(aje.u0(aje.R9, lg8Var.R), lg8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (lg8Var.U) {
                    this.b.g(canvas2);
                    if (lg8Var.T == null) {
                        if (lg8Var.S == null) {
                            pxa pxaVar = new pxa();
                            lg8Var.S = pxaVar;
                            pxaVar.h(ro2.p(-1, 82));
                        }
                        lg8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        lg8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = lg8Var.i0;
                Bitmap bitmap = lg8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (h63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(lg8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = lg8Var.d0;
                        lg8Var.i0 = ss6.B(min, f2 == null ? 250.0f : f2.floatValue(), lg8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (lg8Var.T != null) {
                            lg8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    lg8Var.c0 = null;
                    lg8Var.d0 = null;
                    invalidate();
                }
                if (lg8Var.s) {
                    return;
                }
                jg8 jg8Var = lg8Var.j0;
                if ((jg8Var == null || !((g72) ((ld1) jg8Var).b).w) && (uu6Var = lg8Var.N) != null && uu6Var.h() && lg8Var.N.d()) {
                    if (lg8Var.N.i()) {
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
                    drawable.setBounds((int) (imageReceiver.O0 + nm.M(8.0f)), (int) (imageReceiver.P0 + nm.M(8.0f)), (int) (imageReceiver.O0 + nm.M(30.0f)), (int) (imageReceiver.P0 + nm.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.g(canvas2);
        if (lg8Var.U) {
        }
        f = lg8Var.i0;
        Bitmap bitmap2 = lg8Var.c0;
        if (f == 1.0f) {
        }
        if (lg8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        lg8 lg8Var = this.O;
        uu6 uu6Var = lg8Var.N;
        lg8Var.l(uu6Var != null && uu6Var.M);
    }
}

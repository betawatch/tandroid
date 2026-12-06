// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oe8 extends gf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ se8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe8(se8 se8Var, Context context) {
        super(context);
        this.L = se8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // gf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        ct6 ct6Var;
        Drawable drawable;
        int k;
        se8 se8Var = this.L;
        Paint paint = se8Var.K;
        jm jmVar = this.e;
        ImageReceiver imageReceiver = jmVar != null ? jmVar.k : this.a;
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
        if (!se8Var.e0) {
            ImageReceiver imageReceiver3 = se8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? se8Var.d0 : 0;
            } else {
                k = qo2.k(svb.w0(svb.X9, se8Var.M), se8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (se8Var.P) {
                    this.b.h(canvas2, null);
                    if (se8Var.O == null) {
                        if (se8Var.N == null) {
                            axa axaVar = new axa();
                            se8Var.N = axaVar;
                            axaVar.h(qo2.o(-1, 82));
                        }
                        se8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        se8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = se8Var.W;
                Bitmap bitmap = se8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (n63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(se8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = se8Var.V;
                        se8Var.W = ez6.z(min, f2 == null ? 250.0f : f2.floatValue(), se8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (se8Var.O != null) {
                            se8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    se8Var.U = null;
                    se8Var.V = null;
                    invalidate();
                }
                if (se8Var.s) {
                    return;
                }
                qe8 qe8Var = se8Var.a0;
                if ((qe8Var == null || !((m72) ((gf1) qe8Var).b).s) && (ct6Var = se8Var.I) != null && ct6Var.h() && se8Var.I.d()) {
                    if (se8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + ul.M(8.0f)), (int) (imageReceiver.M0 + ul.M(8.0f)), (int) (imageReceiver.L0 + ul.M(30.0f)), (int) (imageReceiver.M0 + ul.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (se8Var.P) {
        }
        f = se8Var.W;
        Bitmap bitmap2 = se8Var.U;
        if (f == 1.0f) {
        }
        if (se8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        se8 se8Var = this.L;
        ct6 ct6Var = se8Var.I;
        se8Var.i(ct6Var != null && ct6Var.M);
    }
}

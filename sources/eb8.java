// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eb8 extends de0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ ib8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb8(ib8 ib8Var, Context context) {
        super(context);
        this.L = ib8Var;
        this.H = new Paint(1);
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        uq6 uq6Var;
        Drawable drawable;
        wl wlVar = this.e;
        ImageReceiver imageReceiver = wlVar != null ? wlVar.k : this.a;
        if (imageReceiver != null) {
            if (this.c == -1 || this.d == -1) {
                imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
                this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
            } else {
                float width = (getWidth() - this.c) / 2;
                int height = getHeight();
                imageReceiver.i0(width, (height - r5) / 2, this.c, this.d);
                ImageReceiver imageReceiver2 = this.b;
                float width2 = (getWidth() - this.c) / 2;
                int height2 = getHeight();
                imageReceiver2.i0(width2, (height2 - r6) / 2, this.c, this.d);
            }
            imageReceiver.h(canvas, null);
            ib8 ib8Var = this.L;
            if (ib8Var.P) {
                this.b.h(canvas, null);
                if (ib8Var.O == null) {
                    if (ib8Var.N == null) {
                        hta htaVar = new hta();
                        ib8Var.N = htaVar;
                        htaVar.i(fn2.o(-1, 82));
                    }
                    ib8Var.N.setBounds(0, 0, getWidth(), getHeight());
                    ib8Var.N.draw(canvas);
                }
                invalidate();
            }
            float f = ib8Var.W;
            Bitmap bitmap = ib8Var.U;
            if (f != 1.0f) {
                if (bitmap != null) {
                    int interpolation = (int) (v43.f.getInterpolation(1.0f - f) * 255.0f);
                    Paint paint = this.H;
                    paint.setAlpha(interpolation);
                    canvas.drawBitmap(ib8Var.U, 0.0f, 0.0f, paint);
                    long min = Math.min(16L, System.currentTimeMillis() - this.I);
                    Float f2 = ib8Var.V;
                    ib8Var.W = uv6.A(min, f2 == null ? 250.0f : f2.floatValue(), ib8Var.W, 1.0f);
                    this.I = System.currentTimeMillis();
                    invalidate();
                    if (ib8Var.O != null) {
                        ib8Var.b.invalidate();
                    }
                }
            } else if (bitmap != null) {
                bitmap.recycle();
                ib8Var.U = null;
                ib8Var.V = null;
                invalidate();
            }
            if (ib8Var.s) {
                gb8 gb8Var = ib8Var.a0;
                if ((gb8Var == null || !((b62) ((ce1) gb8Var).b).s) && (uq6Var = ib8Var.I) != null && uq6Var.h() && ib8Var.I.d()) {
                    if (ib8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + hl.M(8.0f)), (int) (imageReceiver.M0 + hl.M(8.0f)), (int) (imageReceiver.L0 + hl.M(30.0f)), (int) (imageReceiver.M0 + hl.M(26.0f)));
                    drawable.draw(canvas);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ib8 ib8Var = this.L;
        uq6 uq6Var = ib8Var.I;
        ib8Var.h(uq6Var != null && uq6Var.M);
    }
}

// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ia8 extends df0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ ma8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia8(ma8 ma8Var, Context context) {
        super(context);
        this.L = ma8Var;
        this.H = new Paint(1);
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        lq6 lq6Var;
        Drawable drawable;
        wm wmVar = this.e;
        ImageReceiver imageReceiver = wmVar != null ? wmVar.k : this.a;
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
            ma8 ma8Var = this.L;
            if (ma8Var.P) {
                this.b.h(canvas, null);
                if (ma8Var.O == null) {
                    if (ma8Var.N == null) {
                        isa isaVar = new isa();
                        ma8Var.N = isaVar;
                        isaVar.h(co2.p(-1, 82));
                    }
                    ma8Var.N.setBounds(0, 0, getWidth(), getHeight());
                    ma8Var.N.draw(canvas);
                }
                invalidate();
            }
            float f = ma8Var.W;
            Bitmap bitmap = ma8Var.U;
            if (f != 1.0f) {
                if (bitmap != null) {
                    int interpolation = (int) (r53.f.getInterpolation(1.0f - f) * 255.0f);
                    Paint paint = this.H;
                    paint.setAlpha(interpolation);
                    canvas.drawBitmap(ma8Var.U, 0.0f, 0.0f, paint);
                    long min = Math.min(16L, System.currentTimeMillis() - this.I);
                    Float f2 = ma8Var.V;
                    ma8Var.W = ow6.z(min, f2 == null ? 250.0f : f2.floatValue(), ma8Var.W, 1.0f);
                    this.I = System.currentTimeMillis();
                    invalidate();
                    if (ma8Var.O != null) {
                        ma8Var.b.invalidate();
                    }
                }
            } else if (bitmap != null) {
                bitmap.recycle();
                ma8Var.U = null;
                ma8Var.V = null;
                invalidate();
            }
            if (ma8Var.s) {
                ka8 ka8Var = ma8Var.a0;
                if ((ka8Var == null || !((x62) ((yc1) ka8Var).b).s) && (lq6Var = ma8Var.I) != null && lq6Var.h() && ma8Var.I.d()) {
                    if (ma8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + hm.L(8.0f)), (int) (imageReceiver.M0 + hm.L(8.0f)), (int) (imageReceiver.L0 + hm.L(30.0f)), (int) (imageReceiver.M0 + hm.L(26.0f)));
                    drawable.draw(canvas);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ma8 ma8Var = this.L;
        lq6 lq6Var = ma8Var.I;
        ma8Var.h(lq6Var != null && lq6Var.M);
    }
}

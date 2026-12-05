// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class he8 extends bf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ le8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he8(le8 le8Var, Context context) {
        super(context);
        this.L = le8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // bf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        ws6 ws6Var;
        Drawable drawable;
        int k;
        le8 le8Var = this.L;
        Paint paint = le8Var.K;
        em emVar = this.e;
        ImageReceiver imageReceiver = emVar != null ? emVar.k : this.a;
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
        if (!le8Var.e0) {
            ImageReceiver imageReceiver3 = le8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? le8Var.d0 : 0;
            } else {
                k = mo2.k(lvb.v0(lvb.X9, le8Var.M), le8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (le8Var.P) {
                    this.b.h(canvas2, null);
                    if (le8Var.O == null) {
                        if (le8Var.N == null) {
                            swa swaVar = new swa();
                            le8Var.N = swaVar;
                            swaVar.i(mo2.o(-1, 82));
                        }
                        le8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        le8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = le8Var.W;
                Bitmap bitmap = le8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (j63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(le8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = le8Var.V;
                        le8Var.W = wx6.A(min, f2 == null ? 250.0f : f2.floatValue(), le8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (le8Var.O != null) {
                            le8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    le8Var.U = null;
                    le8Var.V = null;
                    invalidate();
                }
                if (le8Var.s) {
                    return;
                }
                je8 je8Var = le8Var.a0;
                if ((je8Var == null || !((h72) ((se1) je8Var).b).s) && (ws6Var = le8Var.I) != null && ws6Var.h() && le8Var.I.d()) {
                    if (le8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + pl.M(8.0f)), (int) (imageReceiver.M0 + pl.M(8.0f)), (int) (imageReceiver.L0 + pl.M(30.0f)), (int) (imageReceiver.M0 + pl.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (le8Var.P) {
        }
        f = le8Var.W;
        Bitmap bitmap2 = le8Var.U;
        if (f == 1.0f) {
        }
        if (le8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        le8 le8Var = this.L;
        ws6 ws6Var = le8Var.I;
        le8Var.i(ws6Var != null && ws6Var.M);
    }
}

// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ic8 extends ne0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ mc8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic8(mc8 mc8Var, Context context) {
        super(context);
        this.L = mc8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // ne0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        sr6 sr6Var;
        Drawable drawable;
        int k;
        mc8 mc8Var = this.L;
        Paint paint = mc8Var.K;
        vl vlVar = this.e;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : this.a;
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
        if (!mc8Var.e0) {
            ImageReceiver imageReceiver3 = mc8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? mc8Var.d0 : 0;
            } else {
                k = yn2.k(ctb.v0(ctb.X9, mc8Var.M), mc8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (mc8Var.P) {
                    this.b.h(canvas2, null);
                    if (mc8Var.O == null) {
                        if (mc8Var.N == null) {
                            lua luaVar = new lua();
                            mc8Var.N = luaVar;
                            luaVar.i(yn2.o(-1, 82));
                        }
                        mc8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        mc8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = mc8Var.W;
                Bitmap bitmap = mc8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (q53.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(mc8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = mc8Var.V;
                        mc8Var.W = sw6.A(min, f2 == null ? 250.0f : f2.floatValue(), mc8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (mc8Var.O != null) {
                            mc8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    mc8Var.U = null;
                    mc8Var.V = null;
                    invalidate();
                }
                if (mc8Var.s) {
                    return;
                }
                kc8 kc8Var = mc8Var.a0;
                if ((kc8Var == null || !((u62) ((fe1) kc8Var).b).s) && (sr6Var = mc8Var.I) != null && sr6Var.h() && mc8Var.I.d()) {
                    if (mc8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + gl.M(8.0f)), (int) (imageReceiver.M0 + gl.M(8.0f)), (int) (imageReceiver.L0 + gl.M(30.0f)), (int) (imageReceiver.M0 + gl.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (mc8Var.P) {
        }
        f = mc8Var.W;
        Bitmap bitmap2 = mc8Var.U;
        if (f == 1.0f) {
        }
        if (mc8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mc8 mc8Var = this.L;
        sr6 sr6Var = mc8Var.I;
        mc8Var.i(sr6Var != null && sr6Var.M);
    }
}

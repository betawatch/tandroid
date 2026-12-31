// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ed8 extends wf0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ id8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed8(id8 id8Var, Context context) {
        super(context);
        this.O = id8Var;
        this.K = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // wf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        ds6 ds6Var;
        Drawable drawable;
        int l;
        id8 id8Var = this.O;
        Paint paint = id8Var.P;
        en enVar = this.e;
        ImageReceiver imageReceiver = enVar != null ? enVar.k : this.a;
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
        if (!id8Var.n0) {
            ImageReceiver imageReceiver3 = id8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? id8Var.m0 : 0;
            } else {
                l = en2.l(ave.u0(ave.R9, id8Var.R), id8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (id8Var.U) {
                    this.b.g(canvas2);
                    if (id8Var.T == null) {
                        if (id8Var.S == null) {
                            ssa ssaVar = new ssa();
                            id8Var.S = ssaVar;
                            ssaVar.h(en2.p(-1, 82));
                        }
                        id8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        id8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = id8Var.i0;
                Bitmap bitmap = id8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (t43.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(id8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = id8Var.d0;
                        id8Var.i0 = dd8.d(min, f2 == null ? 250.0f : f2.floatValue(), id8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (id8Var.T != null) {
                            id8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    id8Var.c0 = null;
                    id8Var.d0 = null;
                    invalidate();
                }
                if (id8Var.s) {
                    return;
                }
                gd8 gd8Var = id8Var.j0;
                if ((gd8Var == null || !((c62) ((xc1) gd8Var).b).w) && (ds6Var = id8Var.N) != null && ds6Var.h() && id8Var.N.d()) {
                    if (id8Var.N.i()) {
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
                    drawable.setBounds((int) (imageReceiver.O0 + pm.M(8.0f)), (int) (imageReceiver.P0 + pm.M(8.0f)), (int) (imageReceiver.O0 + pm.M(30.0f)), (int) (imageReceiver.P0 + pm.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.g(canvas2);
        if (id8Var.U) {
        }
        f = id8Var.i0;
        Bitmap bitmap2 = id8Var.c0;
        if (f == 1.0f) {
        }
        if (id8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        id8 id8Var = this.O;
        ds6 ds6Var = id8Var.N;
        id8Var.l(ds6Var != null && ds6Var.M);
    }
}

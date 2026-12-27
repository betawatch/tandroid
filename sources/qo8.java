// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qo8 extends vg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ uo8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo8(uo8 uo8Var, Context context) {
        super(context);
        this.O = uo8Var;
        this.K = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // vg0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        t17 t17Var;
        Drawable drawable;
        int l;
        uo8 uo8Var = this.O;
        Paint paint = uo8Var.P;
        pn pnVar = this.e;
        ImageReceiver imageReceiver = pnVar != null ? pnVar.k : this.a;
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
        if (!uo8Var.n0) {
            ImageReceiver imageReceiver3 = uo8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? uo8Var.m0 : 0;
            } else {
                l = gr2.l(ord.u0(ord.R9, uo8Var.R), uo8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (uo8Var.U) {
                    this.b.g(canvas2);
                    if (uo8Var.T == null) {
                        if (uo8Var.S == null) {
                            r8b r8bVar = new r8b();
                            uo8Var.S = r8bVar;
                            r8bVar.h(gr2.p(-1, 82));
                        }
                        uo8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        uo8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = uo8Var.i0;
                Bitmap bitmap = uo8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (d93.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(uo8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = uo8Var.d0;
                        uo8Var.i0 = qz6.A(min, f2 == null ? 250.0f : f2.floatValue(), uo8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (uo8Var.T != null) {
                            uo8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    uo8Var.c0 = null;
                    uo8Var.d0 = null;
                    invalidate();
                }
                if (uo8Var.s) {
                    return;
                }
                so8 so8Var = uo8Var.j0;
                if ((so8Var == null || !((g92) ((ue1) so8Var).b).w) && (t17Var = uo8Var.N) != null && t17Var.h() && uo8Var.N.d()) {
                    if (uo8Var.N.i()) {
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
                    drawable.setBounds((int) (imageReceiver.O0 + an.M(8.0f)), (int) (imageReceiver.P0 + an.M(8.0f)), (int) (imageReceiver.O0 + an.M(30.0f)), (int) (imageReceiver.P0 + an.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.g(canvas2);
        if (uo8Var.U) {
        }
        f = uo8Var.i0;
        Bitmap bitmap2 = uo8Var.c0;
        if (f == 1.0f) {
        }
        if (uo8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        uo8 uo8Var = this.O;
        t17 t17Var = uo8Var.N;
        uo8Var.l(t17Var != null && t17Var.M);
    }
}

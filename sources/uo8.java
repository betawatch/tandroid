// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uo8 extends yg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ yo8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo8(yo8 yo8Var, Context context) {
        super(context);
        this.O = yo8Var;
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
        a27 a27Var;
        Drawable drawable;
        int l;
        yo8 yo8Var = this.O;
        Paint paint = yo8Var.P;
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
        if (!yo8Var.n0) {
            ImageReceiver imageReceiver3 = yo8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? yo8Var.m0 : 0;
            } else {
                l = or2.l(l8c.u0(l8c.R9, yo8Var.R), yo8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (yo8Var.U) {
                    this.b.g(canvas2);
                    if (yo8Var.T == null) {
                        if (yo8Var.S == null) {
                            y8b y8bVar = new y8b();
                            yo8Var.S = y8bVar;
                            y8bVar.h(or2.p(-1, 82));
                        }
                        yo8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        yo8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = yo8Var.i0;
                Bitmap bitmap = yo8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (m93.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(yo8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = yo8Var.d0;
                        yo8Var.i0 = yz6.A(min, f2 == null ? 250.0f : f2.floatValue(), yo8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (yo8Var.T != null) {
                            yo8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    yo8Var.c0 = null;
                    yo8Var.d0 = null;
                    invalidate();
                }
                if (yo8Var.s) {
                    return;
                }
                wo8 wo8Var = yo8Var.j0;
                if ((wo8Var == null || !((n92) ((af1) wo8Var).b).w) && (a27Var = yo8Var.N) != null && a27Var.h() && yo8Var.N.d()) {
                    if (yo8Var.N.i()) {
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
        if (yo8Var.U) {
        }
        f = yo8Var.i0;
        Bitmap bitmap2 = yo8Var.c0;
        if (f == 1.0f) {
        }
        if (yo8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yo8 yo8Var = this.O;
        a27 a27Var = yo8Var.N;
        yo8Var.l(a27Var != null && a27Var.M);
    }
}

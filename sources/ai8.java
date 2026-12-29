// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ai8 extends cg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ ei8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai8(ei8 ei8Var, Context context) {
        super(context);
        this.O = ei8Var;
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
        bw6 bw6Var;
        Drawable drawable;
        int l;
        ei8 ei8Var = this.O;
        Paint paint = ei8Var.P;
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
        if (!ei8Var.n0) {
            ImageReceiver imageReceiver3 = ei8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? ei8Var.m0 : 0;
            } else {
                l = so2.l(yle.u0(yle.R9, ei8Var.R), ei8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (ei8Var.U) {
                    this.b.g(canvas2);
                    if (ei8Var.T == null) {
                        if (ei8Var.S == null) {
                            kza kzaVar = new kza();
                            ei8Var.S = kzaVar;
                            kzaVar.h(so2.p(-1, 82));
                        }
                        ei8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        ei8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = ei8Var.i0;
                Bitmap bitmap = ei8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (i63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(ei8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = ei8Var.d0;
                        ei8Var.i0 = zt6.B(min, f2 == null ? 250.0f : f2.floatValue(), ei8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (ei8Var.T != null) {
                            ei8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    ei8Var.c0 = null;
                    ei8Var.d0 = null;
                    invalidate();
                }
                if (ei8Var.s) {
                    return;
                }
                ci8 ci8Var = ei8Var.j0;
                if ((ci8Var == null || !((h72) ((md1) ci8Var).b).w) && (bw6Var = ei8Var.N) != null && bw6Var.h() && ei8Var.N.d()) {
                    if (ei8Var.N.i()) {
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
        if (ei8Var.U) {
        }
        f = ei8Var.i0;
        Bitmap bitmap2 = ei8Var.c0;
        if (f == 1.0f) {
        }
        if (ei8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ei8 ei8Var = this.O;
        bw6 bw6Var = ei8Var.N;
        ei8Var.l(bw6Var != null && bw6Var.M);
    }
}

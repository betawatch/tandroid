// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qn8 extends vg0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ un8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn8(un8 un8Var, Context context) {
        super(context);
        this.O = un8Var;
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
        f17 f17Var;
        Drawable drawable;
        int l;
        un8 un8Var = this.O;
        Paint paint = un8Var.P;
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
        if (!un8Var.n0) {
            ImageReceiver imageReceiver3 = un8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? un8Var.m0 : 0;
            } else {
                l = fr2.l(fqd.u0(fqd.R9, un8Var.R), un8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (un8Var.U) {
                    this.b.g(canvas2);
                    if (un8Var.T == null) {
                        if (un8Var.S == null) {
                            s7b s7bVar = new s7b();
                            un8Var.S = s7bVar;
                            s7bVar.h(fr2.p(-1, 82));
                        }
                        un8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        un8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = un8Var.i0;
                Bitmap bitmap = un8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (c93.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(un8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = un8Var.d0;
                        un8Var.i0 = cz6.A(min, f2 == null ? 250.0f : f2.floatValue(), un8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (un8Var.T != null) {
                            un8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    un8Var.c0 = null;
                    un8Var.d0 = null;
                    invalidate();
                }
                if (un8Var.s) {
                    return;
                }
                sn8 sn8Var = un8Var.j0;
                if ((sn8Var == null || !((f92) ((te1) sn8Var).b).w) && (f17Var = un8Var.N) != null && f17Var.h() && un8Var.N.d()) {
                    if (un8Var.N.i()) {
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
        if (un8Var.U) {
        }
        f = un8Var.i0;
        Bitmap bitmap2 = un8Var.c0;
        if (f == 1.0f) {
        }
        if (un8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        un8 un8Var = this.O;
        f17 f17Var = un8Var.N;
        un8Var.l(f17Var != null && f17Var.M);
    }
}

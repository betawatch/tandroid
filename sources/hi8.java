// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hi8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ li8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi8(li8 li8Var, Context context) {
        super(context);
        this.L = li8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // mf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        xv6 xv6Var;
        Drawable drawable;
        int l;
        li8 li8Var = this.L;
        Paint paint = li8Var.M;
        qm qmVar = this.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : this.a;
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
        if (!li8Var.k0) {
            ImageReceiver imageReceiver3 = li8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? li8Var.j0 : 0;
            } else {
                l = fp2.l(p0c.u0(p0c.R9, li8Var.O), li8Var.j0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (li8Var.R) {
                    this.b.g(canvas2);
                    if (li8Var.Q == null) {
                        if (li8Var.P == null) {
                            d1b d1bVar = new d1b();
                            li8Var.P = d1bVar;
                            d1bVar.h(fp2.p(-1, 82));
                        }
                        li8Var.P.setBounds(0, 0, getWidth(), getHeight());
                        li8Var.P.draw(canvas2);
                    }
                    invalidate();
                }
                f = li8Var.f0;
                Bitmap bitmap = li8Var.W;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (a73.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(li8Var.W, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = li8Var.a0;
                        li8Var.f0 = j47.w(min, f2 == null ? 250.0f : f2.floatValue(), li8Var.f0, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (li8Var.Q != null) {
                            li8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    li8Var.W = null;
                    li8Var.a0 = null;
                    invalidate();
                }
                if (li8Var.s) {
                    return;
                }
                ji8 ji8Var = li8Var.g0;
                if ((ji8Var == null || !((i72) ((bf1) ji8Var).b).w) && (xv6Var = li8Var.K) != null && xv6Var.h() && li8Var.K.d()) {
                    if (li8Var.K.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + bm.M(8.0f)), (int) (imageReceiver.M0 + bm.M(8.0f)), (int) (imageReceiver.L0 + bm.M(30.0f)), (int) (imageReceiver.M0 + bm.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.g(canvas2);
        if (li8Var.R) {
        }
        f = li8Var.f0;
        Bitmap bitmap2 = li8Var.W;
        if (f == 1.0f) {
        }
        if (li8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        li8 li8Var = this.L;
        xv6 xv6Var = li8Var.K;
        li8Var.l(xv6Var != null && xv6Var.M);
    }
}

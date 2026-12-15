// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mg8 extends mf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ qg8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg8(qg8 qg8Var, Context context) {
        super(context);
        this.L = qg8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // mf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        qu6 qu6Var;
        Drawable drawable;
        int k;
        qg8 qg8Var = this.L;
        Paint paint = qg8Var.M;
        qm qmVar = this.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : this.a;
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
        if (!qg8Var.k0) {
            ImageReceiver imageReceiver3 = qg8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? qg8Var.j0 : 0;
            } else {
                k = hp2.k(vxb.u0(vxb.R9, qg8Var.O), qg8Var.j0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (qg8Var.R) {
                    this.b.h(canvas2, null);
                    if (qg8Var.Q == null) {
                        if (qg8Var.P == null) {
                            zya zyaVar = new zya();
                            qg8Var.P = zyaVar;
                            zyaVar.h(hp2.o(-1, 82));
                        }
                        qg8Var.P.setBounds(0, 0, getWidth(), getHeight());
                        qg8Var.P.draw(canvas2);
                    }
                    invalidate();
                }
                f = qg8Var.f0;
                Bitmap bitmap = qg8Var.W;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (f73.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(qg8Var.W, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = qg8Var.a0;
                        qg8Var.f0 = a37.w(min, f2 == null ? 250.0f : f2.floatValue(), qg8Var.f0, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (qg8Var.Q != null) {
                            qg8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    qg8Var.W = null;
                    qg8Var.a0 = null;
                    invalidate();
                }
                if (qg8Var.s) {
                    return;
                }
                og8 og8Var = qg8Var.g0;
                if ((og8Var == null || !((n72) ((ff1) og8Var).b).w) && (qu6Var = qg8Var.K) != null && qu6Var.h() && qg8Var.K.d()) {
                    if (qg8Var.K.i()) {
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
        imageReceiver.h(canvas2, null);
        if (qg8Var.R) {
        }
        f = qg8Var.f0;
        Bitmap bitmap2 = qg8Var.W;
        if (f == 1.0f) {
        }
        if (qg8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qg8 qg8Var = this.L;
        qu6 qu6Var = qg8Var.K;
        qg8Var.l(qu6Var != null && qu6Var.M);
    }
}

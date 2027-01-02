// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ma8 extends vf0 {
    public final Paint K;
    public long L;
    public Drawable M;
    public Drawable N;
    public final /* synthetic */ qa8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma8(qa8 qa8Var, Context context) {
        super(context);
        this.O = qa8Var;
        this.K = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0150  */
    @Override // vf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        vp6 vp6Var;
        Drawable drawable;
        int l;
        qa8 qa8Var = this.O;
        Paint paint = qa8Var.P;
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
        if (!qa8Var.n0) {
            ImageReceiver imageReceiver3 = qa8Var.a.getImageReceiver();
            if (imageReceiver3.D() && imageReceiver3.l1 == 1.0f && imageReceiver3.U0) {
                Bitmap m = imageReceiver3.m();
                l = (m == null || m.hasAlpha()) ? qa8Var.m0 : 0;
            } else {
                l = im2.l(eve.u0(eve.R9, qa8Var.R), qa8Var.m0);
            }
            if (l != 0) {
                paint.setColor(l);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.g(canvas2);
                if (qa8Var.U) {
                    this.b.g(canvas2);
                    if (qa8Var.T == null) {
                        if (qa8Var.S == null) {
                            wna wnaVar = new wna();
                            qa8Var.S = wnaVar;
                            wnaVar.h(im2.p(-1, 82));
                        }
                        qa8Var.S.setBounds(0, 0, getWidth(), getHeight());
                        qa8Var.S.draw(canvas2);
                    }
                    invalidate();
                }
                f = qa8Var.i0;
                Bitmap bitmap = qa8Var.c0;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (q33.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.K;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(qa8Var.c0, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.L);
                        Float f2 = qa8Var.d0;
                        qa8Var.i0 = s98.d(min, f2 == null ? 250.0f : f2.floatValue(), qa8Var.i0, 1.0f);
                        this.L = System.currentTimeMillis();
                        invalidate();
                        if (qa8Var.T != null) {
                            qa8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    qa8Var.c0 = null;
                    qa8Var.d0 = null;
                    invalidate();
                }
                if (qa8Var.s) {
                    return;
                }
                oa8 oa8Var = qa8Var.j0;
                if ((oa8Var == null || !((p52) ((rc1) oa8Var).b).w) && (vp6Var = qa8Var.N) != null && vp6Var.h() && qa8Var.N.d()) {
                    if (qa8Var.N.i()) {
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
        if (qa8Var.U) {
        }
        f = qa8Var.i0;
        Bitmap bitmap2 = qa8Var.c0;
        if (f == 1.0f) {
        }
        if (qa8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qa8 qa8Var = this.O;
        vp6 vp6Var = qa8Var.N;
        qa8Var.l(vp6Var != null && vp6Var.M);
    }
}

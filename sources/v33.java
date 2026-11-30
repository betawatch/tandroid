// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class v33 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ w33 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v33(w33 w33Var, Context context) {
        super(context);
        this.s = w33Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = new Matrix();
        this.e = new Matrix();
        this.f = new Matrix();
        this.h = new Matrix();
        this.n = new Matrix();
        this.r = new Matrix();
    }

    private float getContainerHeight() {
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? hl.m : 0.0f)) - this.s.f.E) - hl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - hl.M(32.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
    
        if (r15 != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0060, code lost:
    
        if (r15 == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Matrix matrix, boolean z) {
        int currentWidth;
        int currentHeight;
        mq6 mq6Var;
        w33 w33Var = this.s;
        currentWidth = w33Var.getCurrentWidth();
        currentHeight = w33Var.getCurrentHeight();
        f43 f43Var = w33Var.x;
        int i = f43Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((f43Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (w33Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(f43Var.d, f43Var.e);
        float f6 = (f43Var.f / f3) * containerWidth;
        zbb zbbVar = w33Var.y;
        if (zbbVar != null && (mq6Var = zbbVar.m0) != null) {
            if (z) {
                f = mq6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = f43Var.b;
        float f8 = f43Var.c;
        if (w33Var.E && z) {
            mq6 mq6Var2 = w33Var.y.m0;
            float f9 = mq6Var2 == null ? 0.0f : !z2 ? mq6Var2.a : mq6Var2.b;
            f8 = mq6Var2 == null ? 0.0f : !z2 ? mq6Var2.b : mq6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        zbb zbbVar2 = w33Var.y;
        float f10 = zbbVar2.Q + f43Var.g + i;
        mq6 mq6Var3 = zbbVar2.m0;
        if (mq6Var3 != null) {
            if (z) {
                f2 = mq6Var3.d + mq6Var3.k;
            }
            f2 = f10;
        }
        matrix.preRotate(f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01da, code lost:
    
        if (r9.l != false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, boolean z) {
        float f;
        float f2;
        Canvas canvas2;
        float f3;
        boolean z2;
        boolean z3;
        float f4;
        float f5;
        w33 w33Var = this.s;
        int[] iArr = w33Var.s;
        int[] iArr2 = w33Var.w;
        ffb ffbVar = w33Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (w33Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, ffbVar.getWidth(), ffbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - w33Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (w33Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (w33Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = ffbVar.getWidth();
            float height = ffbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = hl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            hl.W1(w33Var.r, rectF, rectF2, rectF);
            float V1 = hl.V1(w33Var.r, hl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = w33Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(ffbVar.getWidth() / w33Var.y.i0, ffbVar.getHeight() / w33Var.y.j0);
        matrix.preConcat(w33Var.y.n0);
        matrix.preTranslate(ffbVar.getContentWidth() / f2, ffbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + hl.M(16.0f), se4.e(getContainerHeight(), hl.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? hl.m : 0.0f));
        if (z) {
            float f7 = w33Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = hl.h0;
                matrix.getValues(fArr);
                float[] fArr2 = hl.i0;
                matrix4.getValues(fArr2);
                hl.Z1(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-w33Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                zbb zbbVar = w33Var.y;
                int i = zbbVar.Q;
                mq6 mq6Var = zbbVar.m0;
                boolean z4 = ((i + (mq6Var != null ? mq6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = ffbVar.getContentWidth();
                float contentHeight = ffbVar.getContentHeight();
                mq6 mq6Var2 = w33Var.y.m0;
                if (mq6Var2 != null) {
                    f4 = mq6Var2.e;
                    f5 = mq6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float S1 = hl.S1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * S1, (-f9) * S1, f8 * S1, f9 * S1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                mm mmVar = w33Var.b;
                if (w33Var.E) {
                    k43 k43Var = w33Var.f.M;
                    if (k43Var != null) {
                        z2 = k43Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    mq6 mq6Var3 = w33Var.y.m0;
                    if (mq6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = mmVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = se4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-ffbVar.getContentWidth()) / f3, (-ffbVar.getContentHeight()) / f3);
                matrix.preTranslate((-ffbVar.getContentWidth()) / f3, (-ffbVar.getContentHeight()) / f3);
                float f11 = w33Var.r;
                float[] fArr3 = hl.h0;
                matrix.getValues(fArr3);
                float[] fArr4 = hl.i0;
                matrix2.getValues(fArr4);
                hl.Z1(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = ffbVar.R;
                Matrix matrix7 = ffbVar.a0;
                if (ffbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(ffbVar.getContentWidth() / ffbVar.getWidth(), ffbVar.getContentHeight() / ffbVar.getHeight());
                    canvas2.concat(ffbVar.k0);
                    ffbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (ffbVar.a != null && ffbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(ffbVar.d.k0 / ffbVar.a.getWidth(), ffbVar.d.l0 / ffbVar.a.getHeight());
                    paint2.setAlpha(lq7.d4);
                    canvas2.drawBitmap(ffbVar.a, matrix7, paint2);
                }
                canvas2.restore();
                if (z) {
                    return;
                }
                canvas2.restore();
                return;
            }
        } else {
            f3 = f2;
        }
        z2 = true;
        a(matrix, z2);
        a(matrix2, false);
        mm mmVar2 = w33Var.b;
        if (w33Var.E) {
        }
        float d2 = mmVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = se4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-ffbVar.getContentWidth()) / f3, (-ffbVar.getContentHeight()) / f3);
        matrix.preTranslate((-ffbVar.getContentWidth()) / f3, (-ffbVar.getContentHeight()) / f3);
        float f112 = w33Var.r;
        float[] fArr32 = hl.h0;
        matrix.getValues(fArr32);
        float[] fArr42 = hl.i0;
        matrix2.getValues(fArr42);
        hl.Z1(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = ffbVar.R;
        Matrix matrix72 = ffbVar.a0;
        if (ffbVar.n == null) {
        }
        canvas2.restore();
        if (z) {
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.s.y == null) {
            return;
        }
        b(canvas, false);
    }
}

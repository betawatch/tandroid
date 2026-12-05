// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class j53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ k53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j53(k53 k53Var, Context context) {
        super(context);
        this.s = k53Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? pl.m : 0.0f)) - this.s.f.E) - pl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - pl.M(32.0f);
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
        os6 os6Var;
        k53 k53Var = this.s;
        currentWidth = k53Var.getCurrentWidth();
        currentHeight = k53Var.getCurrentHeight();
        t53 t53Var = k53Var.x;
        int i = t53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((t53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (k53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(t53Var.d, t53Var.e);
        float f6 = (t53Var.f / f3) * containerWidth;
        lfb lfbVar = k53Var.y;
        if (lfbVar != null && (os6Var = lfbVar.m0) != null) {
            if (z) {
                f = os6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = t53Var.b;
        float f8 = t53Var.c;
        if (k53Var.E && z) {
            os6 os6Var2 = k53Var.y.m0;
            float f9 = os6Var2 == null ? 0.0f : !z2 ? os6Var2.a : os6Var2.b;
            f8 = os6Var2 == null ? 0.0f : !z2 ? os6Var2.b : os6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        lfb lfbVar2 = k53Var.y;
        float f10 = lfbVar2.Q + t53Var.g + i;
        os6 os6Var3 = lfbVar2.m0;
        if (os6Var3 != null) {
            if (z) {
                f2 = os6Var3.d + os6Var3.k;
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
        k53 k53Var = this.s;
        int[] iArr = k53Var.s;
        int[] iArr2 = k53Var.w;
        qib qibVar = k53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (k53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, qibVar.getWidth(), qibVar.getHeight(), (int) (Math.min(1.0f, (1.0f - k53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (k53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (k53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = qibVar.getWidth();
            float height = qibVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pl.X1(k53Var.r, rectF, rectF2, rectF);
            float W1 = pl.W1(k53Var.r, pl.M(12.0f), 0);
            this.b.addRoundRect(rectF, W1, W1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = k53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(qibVar.getWidth() / k53Var.y.i0, qibVar.getHeight() / k53Var.y.j0);
        matrix.preConcat(k53Var.y.n0);
        matrix.preTranslate(qibVar.getContentWidth() / f2, qibVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + pl.M(16.0f), tg4.e(getContainerHeight(), pl.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? pl.m : 0.0f));
        if (z) {
            float f7 = k53Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = pl.i0;
                matrix.getValues(fArr);
                float[] fArr2 = pl.j0;
                matrix4.getValues(fArr2);
                pl.a2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-k53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                lfb lfbVar = k53Var.y;
                int i = lfbVar.Q;
                os6 os6Var = lfbVar.m0;
                boolean z4 = ((i + (os6Var != null ? os6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = qibVar.getContentWidth();
                float contentHeight = qibVar.getContentHeight();
                os6 os6Var2 = k53Var.y.m0;
                if (os6Var2 != null) {
                    f4 = os6Var2.e;
                    f5 = os6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float T1 = pl.T1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * T1, (-f9) * T1, f8 * T1, f9 * T1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                um umVar = k53Var.b;
                if (k53Var.E) {
                    y53 y53Var = k53Var.f.M;
                    if (y53Var != null) {
                        z2 = y53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    os6 os6Var3 = k53Var.y.m0;
                    if (os6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = umVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = tg4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-qibVar.getContentWidth()) / f3, (-qibVar.getContentHeight()) / f3);
                matrix.preTranslate((-qibVar.getContentWidth()) / f3, (-qibVar.getContentHeight()) / f3);
                float f11 = k53Var.r;
                float[] fArr3 = pl.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = pl.j0;
                matrix2.getValues(fArr4);
                pl.a2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = qibVar.R;
                Matrix matrix7 = qibVar.a0;
                if (qibVar.n == null) {
                    canvas2.save();
                    canvas2.scale(qibVar.getContentWidth() / qibVar.getWidth(), qibVar.getContentHeight() / qibVar.getHeight());
                    canvas2.concat(qibVar.k0);
                    qibVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (qibVar.a != null && qibVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(qibVar.d.k0 / qibVar.a.getWidth(), qibVar.d.l0 / qibVar.a.getHeight());
                    paint2.setAlpha(rt7.d4);
                    canvas2.drawBitmap(qibVar.a, matrix7, paint2);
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
        um umVar2 = k53Var.b;
        if (k53Var.E) {
        }
        float d2 = umVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = tg4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-qibVar.getContentWidth()) / f3, (-qibVar.getContentHeight()) / f3);
        matrix.preTranslate((-qibVar.getContentWidth()) / f3, (-qibVar.getContentHeight()) / f3);
        float f112 = k53Var.r;
        float[] fArr32 = pl.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = pl.j0;
        matrix2.getValues(fArr42);
        pl.a2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = qibVar.R;
        Matrix matrix72 = qibVar.a0;
        if (qibVar.n == null) {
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

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class t53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ u53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t53(u53 u53Var, Context context) {
        super(context);
        this.s = u53Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? bm.m : 0.0f)) - this.s.f.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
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
        zt6 zt6Var;
        u53 u53Var = this.s;
        currentWidth = u53Var.getCurrentWidth();
        currentHeight = u53Var.getCurrentHeight();
        d63 d63Var = u53Var.x;
        int i = d63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((d63Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (u53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(d63Var.d, d63Var.e);
        float f6 = (d63Var.f / f3) * containerWidth;
        pgb pgbVar = u53Var.y;
        if (pgbVar != null && (zt6Var = pgbVar.m0) != null) {
            if (z) {
                f = zt6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = d63Var.b;
        float f8 = d63Var.c;
        if (u53Var.E && z) {
            zt6 zt6Var2 = u53Var.y.m0;
            float f9 = zt6Var2 == null ? 0.0f : !z2 ? zt6Var2.a : zt6Var2.b;
            f8 = zt6Var2 == null ? 0.0f : !z2 ? zt6Var2.b : zt6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        pgb pgbVar2 = u53Var.y;
        float f10 = pgbVar2.Q + d63Var.g + i;
        zt6 zt6Var3 = pgbVar2.m0;
        if (zt6Var3 != null) {
            if (z) {
                f2 = zt6Var3.d + zt6Var3.k;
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
        u53 u53Var = this.s;
        int[] iArr = u53Var.s;
        int[] iArr2 = u53Var.w;
        vjb vjbVar = u53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (u53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, vjbVar.getWidth(), vjbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - u53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (u53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (u53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = vjbVar.getWidth();
            float height = vjbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Y1(u53Var.r, rectF, rectF2, rectF);
            float X1 = bm.X1(u53Var.r, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = u53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(vjbVar.getWidth() / u53Var.y.i0, vjbVar.getHeight() / u53Var.y.j0);
        matrix.preConcat(u53Var.y.n0);
        matrix.preTranslate(vjbVar.getContentWidth() / f2, vjbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + bm.M(16.0f), bh4.e(getContainerHeight(), bm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? bm.m : 0.0f));
        if (z) {
            float f7 = u53Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = bm.i0;
                matrix.getValues(fArr);
                float[] fArr2 = bm.j0;
                matrix4.getValues(fArr2);
                bm.b2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-u53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                pgb pgbVar = u53Var.y;
                int i = pgbVar.Q;
                zt6 zt6Var = pgbVar.m0;
                boolean z4 = ((i + (zt6Var != null ? zt6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = vjbVar.getContentWidth();
                float contentHeight = vjbVar.getContentHeight();
                zt6 zt6Var2 = u53Var.y.m0;
                if (zt6Var2 != null) {
                    f4 = zt6Var2.e;
                    f5 = zt6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float U1 = bm.U1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * U1, (-f9) * U1, f8 * U1, f9 * U1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                gn gnVar = u53Var.b;
                if (u53Var.E) {
                    i63 i63Var = u53Var.f.M;
                    if (i63Var != null) {
                        z2 = i63Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    zt6 zt6Var3 = u53Var.y.m0;
                    if (zt6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = gnVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = bh4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-vjbVar.getContentWidth()) / f3, (-vjbVar.getContentHeight()) / f3);
                matrix.preTranslate((-vjbVar.getContentWidth()) / f3, (-vjbVar.getContentHeight()) / f3);
                float f11 = u53Var.r;
                float[] fArr3 = bm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = bm.j0;
                matrix2.getValues(fArr4);
                bm.b2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = vjbVar.R;
                Matrix matrix7 = vjbVar.a0;
                if (vjbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(vjbVar.getContentWidth() / vjbVar.getWidth(), vjbVar.getContentHeight() / vjbVar.getHeight());
                    canvas2.concat(vjbVar.k0);
                    vjbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (vjbVar.a != null && vjbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(vjbVar.d.k0 / vjbVar.a.getWidth(), vjbVar.d.l0 / vjbVar.a.getHeight());
                    paint2.setAlpha(dv7.d4);
                    canvas2.drawBitmap(vjbVar.a, matrix7, paint2);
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
        gn gnVar2 = u53Var.b;
        if (u53Var.E) {
        }
        float d2 = gnVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = bh4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-vjbVar.getContentWidth()) / f3, (-vjbVar.getContentHeight()) / f3);
        matrix.preTranslate((-vjbVar.getContentWidth()) / f3, (-vjbVar.getContentHeight()) / f3);
        float f112 = u53Var.r;
        float[] fArr32 = bm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = bm.j0;
        matrix2.getValues(fArr42);
        bm.b2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = vjbVar.R;
        Matrix matrix72 = vjbVar.a0;
        if (vjbVar.n == null) {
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

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class q43 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ r43 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q43(r43 r43Var, Context context) {
        super(context);
        this.s = r43Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? gl.m : 0.0f)) - this.s.f.E) - gl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - gl.M(32.0f);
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
        kr6 kr6Var;
        r43 r43Var = this.s;
        currentWidth = r43Var.getCurrentWidth();
        currentHeight = r43Var.getCurrentHeight();
        a53 a53Var = r43Var.x;
        int i = a53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((a53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (r43Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(a53Var.d, a53Var.e);
        float f6 = (a53Var.f / f3) * containerWidth;
        cdb cdbVar = r43Var.y;
        if (cdbVar != null && (kr6Var = cdbVar.m0) != null) {
            if (z) {
                f = kr6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = a53Var.b;
        float f8 = a53Var.c;
        if (r43Var.E && z) {
            kr6 kr6Var2 = r43Var.y.m0;
            float f9 = kr6Var2 == null ? 0.0f : !z2 ? kr6Var2.a : kr6Var2.b;
            f8 = kr6Var2 == null ? 0.0f : !z2 ? kr6Var2.b : kr6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        cdb cdbVar2 = r43Var.y;
        float f10 = cdbVar2.Q + a53Var.g + i;
        kr6 kr6Var3 = cdbVar2.m0;
        if (kr6Var3 != null) {
            if (z) {
                f2 = kr6Var3.d + kr6Var3.k;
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
        r43 r43Var = this.s;
        int[] iArr = r43Var.s;
        int[] iArr2 = r43Var.w;
        jgb jgbVar = r43Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (r43Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, jgbVar.getWidth(), jgbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - r43Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (r43Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (r43Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = jgbVar.getWidth();
            float height = jgbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            gl.W1(r43Var.r, rectF, rectF2, rectF);
            float V1 = gl.V1(r43Var.r, gl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = r43Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(jgbVar.getWidth() / r43Var.y.i0, jgbVar.getHeight() / r43Var.y.j0);
        matrix.preConcat(r43Var.y.n0);
        matrix.preTranslate(jgbVar.getContentWidth() / f2, jgbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + gl.M(16.0f), of4.e(getContainerHeight(), gl.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? gl.m : 0.0f));
        if (z) {
            float f7 = r43Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = gl.h0;
                matrix.getValues(fArr);
                float[] fArr2 = gl.i0;
                matrix4.getValues(fArr2);
                gl.Z1(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-r43Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                cdb cdbVar = r43Var.y;
                int i = cdbVar.Q;
                kr6 kr6Var = cdbVar.m0;
                boolean z4 = ((i + (kr6Var != null ? kr6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = jgbVar.getContentWidth();
                float contentHeight = jgbVar.getContentHeight();
                kr6 kr6Var2 = r43Var.y.m0;
                if (kr6Var2 != null) {
                    f4 = kr6Var2.e;
                    f5 = kr6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float S1 = gl.S1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * S1, (-f9) * S1, f8 * S1, f9 * S1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                lm lmVar = r43Var.b;
                if (r43Var.E) {
                    f53 f53Var = r43Var.f.M;
                    if (f53Var != null) {
                        z2 = f53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    kr6 kr6Var3 = r43Var.y.m0;
                    if (kr6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = lmVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = of4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-jgbVar.getContentWidth()) / f3, (-jgbVar.getContentHeight()) / f3);
                matrix.preTranslate((-jgbVar.getContentWidth()) / f3, (-jgbVar.getContentHeight()) / f3);
                float f11 = r43Var.r;
                float[] fArr3 = gl.h0;
                matrix.getValues(fArr3);
                float[] fArr4 = gl.i0;
                matrix2.getValues(fArr4);
                gl.Z1(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = jgbVar.R;
                Matrix matrix7 = jgbVar.a0;
                if (jgbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(jgbVar.getContentWidth() / jgbVar.getWidth(), jgbVar.getContentHeight() / jgbVar.getHeight());
                    canvas2.concat(jgbVar.k0);
                    jgbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (jgbVar.a != null && jgbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(jgbVar.d.k0 / jgbVar.a.getWidth(), jgbVar.d.l0 / jgbVar.a.getHeight());
                    paint2.setAlpha(nr7.d4);
                    canvas2.drawBitmap(jgbVar.a, matrix7, paint2);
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
        lm lmVar2 = r43Var.b;
        if (r43Var.E) {
        }
        float d2 = lmVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = of4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-jgbVar.getContentWidth()) / f3, (-jgbVar.getContentHeight()) / f3);
        matrix.preTranslate((-jgbVar.getContentWidth()) / f3, (-jgbVar.getContentHeight()) / f3);
        float f112 = r43Var.r;
        float[] fArr32 = gl.h0;
        matrix.getValues(fArr32);
        float[] fArr42 = gl.i0;
        matrix2.getValues(fArr42);
        gl.Z1(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = jgbVar.R;
        Matrix matrix72 = jgbVar.a0;
        if (jgbVar.n == null) {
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

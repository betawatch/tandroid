// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class r53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ s53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r53(s53 s53Var, Context context) {
        super(context);
        this.s = s53Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? am.m : 0.0f)) - this.s.f.E) - am.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - am.M(32.0f);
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
        nt6 nt6Var;
        s53 s53Var = this.s;
        currentWidth = s53Var.getCurrentWidth();
        currentHeight = s53Var.getCurrentHeight();
        b63 b63Var = s53Var.x;
        int i = b63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((b63Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (s53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(b63Var.d, b63Var.e);
        float f6 = (b63Var.f / f3) * containerWidth;
        kgb kgbVar = s53Var.y;
        if (kgbVar != null && (nt6Var = kgbVar.m0) != null) {
            if (z) {
                f = nt6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = b63Var.b;
        float f8 = b63Var.c;
        if (s53Var.E && z) {
            nt6 nt6Var2 = s53Var.y.m0;
            float f9 = nt6Var2 == null ? 0.0f : !z2 ? nt6Var2.a : nt6Var2.b;
            f8 = nt6Var2 == null ? 0.0f : !z2 ? nt6Var2.b : nt6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        kgb kgbVar2 = s53Var.y;
        float f10 = kgbVar2.Q + b63Var.g + i;
        nt6 nt6Var3 = kgbVar2.m0;
        if (nt6Var3 != null) {
            if (z) {
                f2 = nt6Var3.d + nt6Var3.k;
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
        s53 s53Var = this.s;
        int[] iArr = s53Var.s;
        int[] iArr2 = s53Var.w;
        qjb qjbVar = s53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (s53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, qjbVar.getWidth(), qjbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - s53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (s53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (s53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = qjbVar.getWidth();
            float height = qjbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = am.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            am.Y1(s53Var.r, rectF, rectF2, rectF);
            float X1 = am.X1(s53Var.r, am.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = s53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(qjbVar.getWidth() / s53Var.y.i0, qjbVar.getHeight() / s53Var.y.j0);
        matrix.preConcat(s53Var.y.n0);
        matrix.preTranslate(qjbVar.getContentWidth() / f2, qjbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + am.M(16.0f), ah4.e(getContainerHeight(), am.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? am.m : 0.0f));
        if (z) {
            float f7 = s53Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = am.i0;
                matrix.getValues(fArr);
                float[] fArr2 = am.j0;
                matrix4.getValues(fArr2);
                am.b2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-s53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                kgb kgbVar = s53Var.y;
                int i = kgbVar.Q;
                nt6 nt6Var = kgbVar.m0;
                boolean z4 = ((i + (nt6Var != null ? nt6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = qjbVar.getContentWidth();
                float contentHeight = qjbVar.getContentHeight();
                nt6 nt6Var2 = s53Var.y.m0;
                if (nt6Var2 != null) {
                    f4 = nt6Var2.e;
                    f5 = nt6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float U1 = am.U1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * U1, (-f9) * U1, f8 * U1, f9 * U1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                fn fnVar = s53Var.b;
                if (s53Var.E) {
                    g63 g63Var = s53Var.f.M;
                    if (g63Var != null) {
                        z2 = g63Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    nt6 nt6Var3 = s53Var.y.m0;
                    if (nt6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = fnVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = ah4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-qjbVar.getContentWidth()) / f3, (-qjbVar.getContentHeight()) / f3);
                matrix.preTranslate((-qjbVar.getContentWidth()) / f3, (-qjbVar.getContentHeight()) / f3);
                float f11 = s53Var.r;
                float[] fArr3 = am.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = am.j0;
                matrix2.getValues(fArr4);
                am.b2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = qjbVar.R;
                Matrix matrix7 = qjbVar.a0;
                if (qjbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(qjbVar.getContentWidth() / qjbVar.getWidth(), qjbVar.getContentHeight() / qjbVar.getHeight());
                    canvas2.concat(qjbVar.k0);
                    qjbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (qjbVar.a != null && qjbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(qjbVar.d.k0 / qjbVar.a.getWidth(), qjbVar.d.l0 / qjbVar.a.getHeight());
                    paint2.setAlpha(ru7.d4);
                    canvas2.drawBitmap(qjbVar.a, matrix7, paint2);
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
        fn fnVar2 = s53Var.b;
        if (s53Var.E) {
        }
        float d2 = fnVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = ah4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-qjbVar.getContentWidth()) / f3, (-qjbVar.getContentHeight()) / f3);
        matrix.preTranslate((-qjbVar.getContentWidth()) / f3, (-qjbVar.getContentHeight()) / f3);
        float f112 = s53Var.r;
        float[] fArr32 = am.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = am.j0;
        matrix2.getValues(fArr42);
        am.b2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = qjbVar.R;
        Matrix matrix72 = qjbVar.a0;
        if (qjbVar.n == null) {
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

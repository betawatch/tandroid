// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class i53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ j53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i53(j53 j53Var, Context context) {
        super(context);
        this.s = j53Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? nm.m : 0.0f)) - this.s.f.H) - nm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - nm.M(32.0f);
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
        tv6 tv6Var;
        j53 j53Var = this.s;
        currentWidth = j53Var.getCurrentWidth();
        currentHeight = j53Var.getCurrentHeight();
        s53 s53Var = j53Var.x;
        int i = s53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((s53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (j53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(s53Var.d, s53Var.e);
        float f6 = (s53Var.f / f3) * containerWidth;
        fib fibVar = j53Var.y;
        if (fibVar != null && (tv6Var = fibVar.m0) != null) {
            if (z) {
                f = tv6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = s53Var.b;
        float f8 = s53Var.c;
        if (j53Var.H && z) {
            tv6 tv6Var2 = j53Var.y.m0;
            float f9 = tv6Var2 == null ? 0.0f : !z2 ? tv6Var2.a : tv6Var2.b;
            f8 = tv6Var2 == null ? 0.0f : !z2 ? tv6Var2.b : tv6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        fib fibVar2 = j53Var.y;
        float f10 = fibVar2.Q + s53Var.g + i;
        tv6 tv6Var3 = fibVar2.m0;
        if (tv6Var3 != null) {
            if (z) {
                f2 = tv6Var3.d + tv6Var3.k;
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
        j53 j53Var = this.s;
        int[] iArr = j53Var.s;
        int[] iArr2 = j53Var.w;
        hlb hlbVar = j53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (j53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, hlbVar.getWidth(), hlbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - j53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (j53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (j53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = hlbVar.getWidth();
            float height = hlbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            nm.Z1(j53Var.r, rectF, rectF2, rectF);
            float Y1 = nm.Y1(j53Var.r, nm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = j53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(hlbVar.getWidth() / j53Var.y.i0, hlbVar.getHeight() / j53Var.y.j0);
        matrix.preConcat(j53Var.y.n0);
        matrix.preTranslate(hlbVar.getContentWidth() / f2, hlbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + nm.M(16.0f), sh4.x(getContainerHeight(), nm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? nm.m : 0.0f));
        if (z) {
            float f7 = j53Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = nm.i0;
                matrix.getValues(fArr);
                float[] fArr2 = nm.j0;
                matrix4.getValues(fArr2);
                nm.c2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-j53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                fib fibVar = j53Var.y;
                int i = fibVar.Q;
                tv6 tv6Var = fibVar.m0;
                boolean z4 = ((i + (tv6Var != null ? tv6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = hlbVar.getContentWidth();
                float contentHeight = hlbVar.getContentHeight();
                tv6 tv6Var2 = j53Var.y.m0;
                if (tv6Var2 != null) {
                    f4 = tv6Var2.e;
                    f5 = tv6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float V1 = nm.V1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * V1, (-f9) * V1, f8 * V1, f9 * V1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                sn snVar = j53Var.b;
                if (j53Var.H) {
                    x53 x53Var = j53Var.f.P;
                    if (x53Var != null) {
                        z2 = x53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    tv6 tv6Var3 = j53Var.y.m0;
                    if (tv6Var3 != null) {
                    }
                    z3 = false;
                }
                float e = snVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float h = sh4.h(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, h);
                matrix.preSkew(0.0f, h);
                matrix2.preTranslate((-hlbVar.getContentWidth()) / f3, (-hlbVar.getContentHeight()) / f3);
                matrix.preTranslate((-hlbVar.getContentWidth()) / f3, (-hlbVar.getContentHeight()) / f3);
                float f11 = j53Var.r;
                float[] fArr3 = nm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = nm.j0;
                matrix2.getValues(fArr4);
                nm.c2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = hlbVar.U;
                Matrix matrix7 = hlbVar.d0;
                if (hlbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(hlbVar.getContentWidth() / hlbVar.getWidth(), hlbVar.getContentHeight() / hlbVar.getHeight());
                    canvas2.concat(hlbVar.n0);
                    hlbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (hlbVar.a != null && hlbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(hlbVar.d.k0 / hlbVar.a.getWidth(), hlbVar.d.l0 / hlbVar.a.getHeight());
                    paint2.setAlpha(ex7.d4);
                    canvas2.drawBitmap(hlbVar.a, matrix7, paint2);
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
        sn snVar2 = j53Var.b;
        if (j53Var.H) {
        }
        float e2 = snVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float h2 = sh4.h(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, h2);
        matrix.preSkew(0.0f, h2);
        matrix2.preTranslate((-hlbVar.getContentWidth()) / f3, (-hlbVar.getContentHeight()) / f3);
        matrix.preTranslate((-hlbVar.getContentWidth()) / f3, (-hlbVar.getContentHeight()) / f3);
        float f112 = j53Var.r;
        float[] fArr32 = nm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = nm.j0;
        matrix2.getValues(fArr42);
        nm.c2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = hlbVar.U;
        Matrix matrix72 = hlbVar.d0;
        if (hlbVar.n == null) {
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

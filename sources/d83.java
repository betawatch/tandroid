// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class d83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ e83 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d83(e83 e83Var, Context context) {
        super(context);
        this.s = e83Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? an.m : 0.0f)) - this.s.f.H) - an.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - an.M(32.0f);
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
        l17 l17Var;
        e83 e83Var = this.s;
        currentWidth = e83Var.getCurrentWidth();
        currentHeight = e83Var.getCurrentHeight();
        n83 n83Var = e83Var.x;
        int i = n83Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((n83Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (e83Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(n83Var.d, n83Var.e);
        float f6 = (n83Var.f / f3) * containerWidth;
        urb urbVar = e83Var.y;
        if (urbVar != null && (l17Var = urbVar.m0) != null) {
            if (z) {
                f = l17Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = n83Var.b;
        float f8 = n83Var.c;
        if (e83Var.H && z) {
            l17 l17Var2 = e83Var.y.m0;
            float f9 = l17Var2 == null ? 0.0f : !z2 ? l17Var2.a : l17Var2.b;
            f8 = l17Var2 == null ? 0.0f : !z2 ? l17Var2.b : l17Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        urb urbVar2 = e83Var.y;
        float f10 = urbVar2.Q + n83Var.g + i;
        l17 l17Var3 = urbVar2.m0;
        if (l17Var3 != null) {
            if (z) {
                f2 = l17Var3.d + l17Var3.k;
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
        e83 e83Var = this.s;
        int[] iArr = e83Var.s;
        int[] iArr2 = e83Var.w;
        bvb bvbVar = e83Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (e83Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, bvbVar.getWidth(), bvbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - e83Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (e83Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (e83Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = bvbVar.getWidth();
            float height = bvbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = an.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            an.Z1(e83Var.r, rectF, rectF2, rectF);
            float Y1 = an.Y1(e83Var.r, an.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = e83Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(bvbVar.getWidth() / e83Var.y.i0, bvbVar.getHeight() / e83Var.y.j0);
        matrix.preConcat(e83Var.y.n0);
        matrix.preTranslate(bvbVar.getContentWidth() / f2, bvbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + an.M(16.0f), kl4.x(getContainerHeight(), an.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? an.m : 0.0f));
        if (z) {
            float f7 = e83Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = an.i0;
                matrix.getValues(fArr);
                float[] fArr2 = an.j0;
                matrix4.getValues(fArr2);
                an.c2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-e83Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                urb urbVar = e83Var.y;
                int i = urbVar.Q;
                l17 l17Var = urbVar.m0;
                boolean z4 = ((i + (l17Var != null ? l17Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = bvbVar.getContentWidth();
                float contentHeight = bvbVar.getContentHeight();
                l17 l17Var2 = e83Var.y.m0;
                if (l17Var2 != null) {
                    f4 = l17Var2.e;
                    f5 = l17Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float V1 = an.V1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * V1, (-f9) * V1, f8 * V1, f9 * V1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                go goVar = e83Var.b;
                if (e83Var.H) {
                    s83 s83Var = e83Var.f.P;
                    if (s83Var != null) {
                        z2 = s83Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    l17 l17Var3 = e83Var.y.m0;
                    if (l17Var3 != null) {
                    }
                    z3 = false;
                }
                float e = goVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float h = kl4.h(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, h);
                matrix.preSkew(0.0f, h);
                matrix2.preTranslate((-bvbVar.getContentWidth()) / f3, (-bvbVar.getContentHeight()) / f3);
                matrix.preTranslate((-bvbVar.getContentWidth()) / f3, (-bvbVar.getContentHeight()) / f3);
                float f11 = e83Var.r;
                float[] fArr3 = an.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = an.j0;
                matrix2.getValues(fArr4);
                an.c2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = bvbVar.U;
                Matrix matrix7 = bvbVar.d0;
                if (bvbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(bvbVar.getContentWidth() / bvbVar.getWidth(), bvbVar.getContentHeight() / bvbVar.getHeight());
                    canvas2.concat(bvbVar.n0);
                    bvbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (bvbVar.a != null && bvbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(bvbVar.d.k0 / bvbVar.a.getWidth(), bvbVar.d.l0 / bvbVar.a.getHeight());
                    paint2.setAlpha(e38.d4);
                    canvas2.drawBitmap(bvbVar.a, matrix7, paint2);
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
        go goVar2 = e83Var.b;
        if (e83Var.H) {
        }
        float e2 = goVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float h2 = kl4.h(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, h2);
        matrix.preSkew(0.0f, h2);
        matrix2.preTranslate((-bvbVar.getContentWidth()) / f3, (-bvbVar.getContentHeight()) / f3);
        matrix.preTranslate((-bvbVar.getContentWidth()) / f3, (-bvbVar.getContentHeight()) / f3);
        float f112 = e83Var.r;
        float[] fArr32 = an.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = an.j0;
        matrix2.getValues(fArr42);
        an.c2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = bvbVar.U;
        Matrix matrix72 = bvbVar.d0;
        if (bvbVar.n == null) {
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

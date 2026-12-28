// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class h53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ i53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h53(i53 i53Var, Context context) {
        super(context);
        this.s = i53Var;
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
        nu6 nu6Var;
        i53 i53Var = this.s;
        currentWidth = i53Var.getCurrentWidth();
        currentHeight = i53Var.getCurrentHeight();
        r53 r53Var = i53Var.x;
        int i = r53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((r53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (i53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(r53Var.d, r53Var.e);
        float f6 = (r53Var.f / f3) * containerWidth;
        kgb kgbVar = i53Var.y;
        if (kgbVar != null && (nu6Var = kgbVar.m0) != null) {
            if (z) {
                f = nu6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = r53Var.b;
        float f8 = r53Var.c;
        if (i53Var.H && z) {
            nu6 nu6Var2 = i53Var.y.m0;
            float f9 = nu6Var2 == null ? 0.0f : !z2 ? nu6Var2.a : nu6Var2.b;
            f8 = nu6Var2 == null ? 0.0f : !z2 ? nu6Var2.b : nu6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        kgb kgbVar2 = i53Var.y;
        float f10 = kgbVar2.Q + r53Var.g + i;
        nu6 nu6Var3 = kgbVar2.m0;
        if (nu6Var3 != null) {
            if (z) {
                f2 = nu6Var3.d + nu6Var3.k;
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
        i53 i53Var = this.s;
        int[] iArr = i53Var.s;
        int[] iArr2 = i53Var.w;
        mjb mjbVar = i53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (i53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, mjbVar.getWidth(), mjbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - i53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (i53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (i53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = mjbVar.getWidth();
            float height = mjbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            nm.Z1(i53Var.r, rectF, rectF2, rectF);
            float Y1 = nm.Y1(i53Var.r, nm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = i53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(mjbVar.getWidth() / i53Var.y.i0, mjbVar.getHeight() / i53Var.y.j0);
        matrix.preConcat(i53Var.y.n0);
        matrix.preTranslate(mjbVar.getContentWidth() / f2, mjbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + nm.M(16.0f), rh4.x(getContainerHeight(), nm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? nm.m : 0.0f));
        if (z) {
            float f7 = i53Var.r;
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
            matrix3.preRotate(-i53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                kgb kgbVar = i53Var.y;
                int i = kgbVar.Q;
                nu6 nu6Var = kgbVar.m0;
                boolean z4 = ((i + (nu6Var != null ? nu6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = mjbVar.getContentWidth();
                float contentHeight = mjbVar.getContentHeight();
                nu6 nu6Var2 = i53Var.y.m0;
                if (nu6Var2 != null) {
                    f4 = nu6Var2.e;
                    f5 = nu6Var2.f;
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
                sn snVar = i53Var.b;
                if (i53Var.H) {
                    w53 w53Var = i53Var.f.P;
                    if (w53Var != null) {
                        z2 = w53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    nu6 nu6Var3 = i53Var.y.m0;
                    if (nu6Var3 != null) {
                    }
                    z3 = false;
                }
                float e = snVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float h = rh4.h(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, h);
                matrix.preSkew(0.0f, h);
                matrix2.preTranslate((-mjbVar.getContentWidth()) / f3, (-mjbVar.getContentHeight()) / f3);
                matrix.preTranslate((-mjbVar.getContentWidth()) / f3, (-mjbVar.getContentHeight()) / f3);
                float f11 = i53Var.r;
                float[] fArr3 = nm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = nm.j0;
                matrix2.getValues(fArr4);
                nm.c2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = mjbVar.U;
                Matrix matrix7 = mjbVar.d0;
                if (mjbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(mjbVar.getContentWidth() / mjbVar.getWidth(), mjbVar.getContentHeight() / mjbVar.getHeight());
                    canvas2.concat(mjbVar.n0);
                    mjbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (mjbVar.a != null && mjbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(mjbVar.d.k0 / mjbVar.a.getWidth(), mjbVar.d.l0 / mjbVar.a.getHeight());
                    paint2.setAlpha(yv7.d4);
                    canvas2.drawBitmap(mjbVar.a, matrix7, paint2);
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
        sn snVar2 = i53Var.b;
        if (i53Var.H) {
        }
        float e2 = snVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float h2 = rh4.h(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, h2);
        matrix.preSkew(0.0f, h2);
        matrix2.preTranslate((-mjbVar.getContentWidth()) / f3, (-mjbVar.getContentHeight()) / f3);
        matrix.preTranslate((-mjbVar.getContentWidth()) / f3, (-mjbVar.getContentHeight()) / f3);
        float f112 = i53Var.r;
        float[] fArr32 = nm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = nm.j0;
        matrix2.getValues(fArr42);
        nm.c2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = mjbVar.U;
        Matrix matrix72 = mjbVar.d0;
        if (mjbVar.n == null) {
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

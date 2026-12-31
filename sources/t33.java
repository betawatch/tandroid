// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class t33 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ u33 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t33(u33 u33Var, Context context) {
        super(context);
        this.s = u33Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? pm.m : 0.0f)) - this.s.f.H) - pm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - pm.M(32.0f);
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
        wr6 wr6Var;
        u33 u33Var = this.s;
        currentWidth = u33Var.getCurrentWidth();
        currentHeight = u33Var.getCurrentHeight();
        d43 d43Var = u33Var.x;
        int i = d43Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((d43Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (u33Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(d43Var.d, d43Var.e);
        float f6 = (d43Var.f / f3) * containerWidth;
        bbb bbbVar = u33Var.y;
        if (bbbVar != null && (wr6Var = bbbVar.m0) != null) {
            if (z) {
                f = wr6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = d43Var.b;
        float f8 = d43Var.c;
        if (u33Var.H && z) {
            wr6 wr6Var2 = u33Var.y.m0;
            float f9 = wr6Var2 == null ? 0.0f : !z2 ? wr6Var2.a : wr6Var2.b;
            f8 = wr6Var2 == null ? 0.0f : !z2 ? wr6Var2.b : wr6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        bbb bbbVar2 = u33Var.y;
        float f10 = bbbVar2.Q + d43Var.g + i;
        wr6 wr6Var3 = bbbVar2.m0;
        if (wr6Var3 != null) {
            if (z) {
                f2 = wr6Var3.d + wr6Var3.k;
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
        u33 u33Var = this.s;
        int[] iArr = u33Var.s;
        int[] iArr2 = u33Var.w;
        deb debVar = u33Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (u33Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, debVar.getWidth(), debVar.getHeight(), (int) (Math.min(1.0f, (1.0f - u33Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (u33Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (u33Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = debVar.getWidth();
            float height = debVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pm.Z1(u33Var.r, rectF, rectF2, rectF);
            float Y1 = pm.Y1(u33Var.r, pm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = u33Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(debVar.getWidth() / u33Var.y.i0, debVar.getHeight() / u33Var.y.j0);
        matrix.preConcat(u33Var.y.n0);
        matrix.preTranslate(debVar.getContentWidth() / f2, debVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + pm.M(16.0f), of4.y(getContainerHeight(), pm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? pm.m : 0.0f));
        if (z) {
            float f7 = u33Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = pm.i0;
                matrix.getValues(fArr);
                float[] fArr2 = pm.j0;
                matrix4.getValues(fArr2);
                pm.c2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-u33Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                bbb bbbVar = u33Var.y;
                int i = bbbVar.Q;
                wr6 wr6Var = bbbVar.m0;
                boolean z4 = ((i + (wr6Var != null ? wr6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = debVar.getContentWidth();
                float contentHeight = debVar.getContentHeight();
                wr6 wr6Var2 = u33Var.y.m0;
                if (wr6Var2 != null) {
                    f4 = wr6Var2.e;
                    f5 = wr6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float V1 = pm.V1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * V1, (-f9) * V1, f8 * V1, f9 * V1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                un unVar = u33Var.b;
                if (u33Var.H) {
                    i43 i43Var = u33Var.f.P;
                    if (i43Var != null) {
                        z2 = i43Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    wr6 wr6Var3 = u33Var.y.m0;
                    if (wr6Var3 != null) {
                    }
                    z3 = false;
                }
                float e = unVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float g = of4.g(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, g);
                matrix.preSkew(0.0f, g);
                matrix2.preTranslate((-debVar.getContentWidth()) / f3, (-debVar.getContentHeight()) / f3);
                matrix.preTranslate((-debVar.getContentWidth()) / f3, (-debVar.getContentHeight()) / f3);
                float f11 = u33Var.r;
                float[] fArr3 = pm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = pm.j0;
                matrix2.getValues(fArr4);
                pm.c2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = debVar.U;
                Matrix matrix7 = debVar.d0;
                if (debVar.n == null) {
                    canvas2.save();
                    canvas2.scale(debVar.getContentWidth() / debVar.getWidth(), debVar.getContentHeight() / debVar.getHeight());
                    canvas2.concat(debVar.n0);
                    debVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (debVar.a != null && debVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(debVar.d.k0 / debVar.a.getWidth(), debVar.d.l0 / debVar.a.getHeight());
                    paint2.setAlpha(ws7.d4);
                    canvas2.drawBitmap(debVar.a, matrix7, paint2);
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
        un unVar2 = u33Var.b;
        if (u33Var.H) {
        }
        float e2 = unVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float g2 = of4.g(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, g2);
        matrix.preSkew(0.0f, g2);
        matrix2.preTranslate((-debVar.getContentWidth()) / f3, (-debVar.getContentHeight()) / f3);
        matrix.preTranslate((-debVar.getContentWidth()) / f3, (-debVar.getContentHeight()) / f3);
        float f112 = u33Var.r;
        float[] fArr32 = pm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = pm.j0;
        matrix2.getValues(fArr42);
        pm.c2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = debVar.U;
        Matrix matrix72 = debVar.d0;
        if (debVar.n == null) {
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

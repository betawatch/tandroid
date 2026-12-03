// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class k53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ l53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k53(l53 l53Var, Context context) {
        super(context);
        this.s = l53Var;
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
        es6 es6Var;
        l53 l53Var = this.s;
        currentWidth = l53Var.getCurrentWidth();
        currentHeight = l53Var.getCurrentHeight();
        u53 u53Var = l53Var.x;
        int i = u53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((u53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (l53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(u53Var.d, u53Var.e);
        float f6 = (u53Var.f / f3) * containerWidth;
        wdb wdbVar = l53Var.y;
        if (wdbVar != null && (es6Var = wdbVar.m0) != null) {
            if (z) {
                f = es6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = u53Var.b;
        float f8 = u53Var.c;
        if (l53Var.E && z) {
            es6 es6Var2 = l53Var.y.m0;
            float f9 = es6Var2 == null ? 0.0f : !z2 ? es6Var2.a : es6Var2.b;
            f8 = es6Var2 == null ? 0.0f : !z2 ? es6Var2.b : es6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        wdb wdbVar2 = l53Var.y;
        float f10 = wdbVar2.Q + u53Var.g + i;
        es6 es6Var3 = wdbVar2.m0;
        if (es6Var3 != null) {
            if (z) {
                f2 = es6Var3.d + es6Var3.k;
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
        l53 l53Var = this.s;
        int[] iArr = l53Var.s;
        int[] iArr2 = l53Var.w;
        dhb dhbVar = l53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (l53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, dhbVar.getWidth(), dhbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - l53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (l53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (l53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = dhbVar.getWidth();
            float height = dhbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pl.X1(l53Var.r, rectF, rectF2, rectF);
            float W1 = pl.W1(l53Var.r, pl.M(12.0f), 0);
            this.b.addRoundRect(rectF, W1, W1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = l53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(dhbVar.getWidth() / l53Var.y.i0, dhbVar.getHeight() / l53Var.y.j0);
        matrix.preConcat(l53Var.y.n0);
        matrix.preTranslate(dhbVar.getContentWidth() / f2, dhbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + pl.M(16.0f), en4.e(getContainerHeight(), pl.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? pl.m : 0.0f));
        if (z) {
            float f7 = l53Var.r;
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
            matrix3.preRotate(-l53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                wdb wdbVar = l53Var.y;
                int i = wdbVar.Q;
                es6 es6Var = wdbVar.m0;
                boolean z4 = ((i + (es6Var != null ? es6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = dhbVar.getContentWidth();
                float contentHeight = dhbVar.getContentHeight();
                es6 es6Var2 = l53Var.y.m0;
                if (es6Var2 != null) {
                    f4 = es6Var2.e;
                    f5 = es6Var2.f;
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
                um umVar = l53Var.b;
                if (l53Var.E) {
                    z53 z53Var = l53Var.f.M;
                    if (z53Var != null) {
                        z2 = z53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    es6 es6Var3 = l53Var.y.m0;
                    if (es6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = umVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float y = en4.y(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, y);
                matrix.preSkew(0.0f, y);
                matrix2.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
                matrix.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
                float f11 = l53Var.r;
                float[] fArr3 = pl.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = pl.j0;
                matrix2.getValues(fArr4);
                pl.a2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = dhbVar.R;
                Matrix matrix7 = dhbVar.a0;
                if (dhbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(dhbVar.getContentWidth() / dhbVar.getWidth(), dhbVar.getContentHeight() / dhbVar.getHeight());
                    canvas2.concat(dhbVar.k0);
                    dhbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (dhbVar.a != null && dhbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(dhbVar.d.k0 / dhbVar.a.getWidth(), dhbVar.d.l0 / dhbVar.a.getHeight());
                    paint2.setAlpha(es7.d4);
                    canvas2.drawBitmap(dhbVar.a, matrix7, paint2);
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
        um umVar2 = l53Var.b;
        if (l53Var.E) {
        }
        float d2 = umVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float y2 = en4.y(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, y2);
        matrix.preSkew(0.0f, y2);
        matrix2.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
        matrix.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
        float f112 = l53Var.r;
        float[] fArr32 = pl.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = pl.j0;
        matrix2.getValues(fArr42);
        pl.a2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = dhbVar.R;
        Matrix matrix72 = dhbVar.a0;
        if (dhbVar.n == null) {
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

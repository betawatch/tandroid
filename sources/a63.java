// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class a63 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ b63 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a63(b63 b63Var, Context context) {
        super(context);
        this.s = b63Var;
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
        ov6 ov6Var;
        b63 b63Var = this.s;
        currentWidth = b63Var.getCurrentWidth();
        currentHeight = b63Var.getCurrentHeight();
        k63 k63Var = b63Var.x;
        int i = k63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((k63Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (b63Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(k63Var.d, k63Var.e);
        float f6 = (k63Var.f / f3) * containerWidth;
        hkb hkbVar = b63Var.y;
        if (hkbVar != null && (ov6Var = hkbVar.m0) != null) {
            if (z) {
                f = ov6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = k63Var.b;
        float f8 = k63Var.c;
        if (b63Var.E && z) {
            ov6 ov6Var2 = b63Var.y.m0;
            float f9 = ov6Var2 == null ? 0.0f : !z2 ? ov6Var2.a : ov6Var2.b;
            f8 = ov6Var2 == null ? 0.0f : !z2 ? ov6Var2.b : ov6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        hkb hkbVar2 = b63Var.y;
        float f10 = hkbVar2.Q + k63Var.g + i;
        ov6 ov6Var3 = hkbVar2.m0;
        if (ov6Var3 != null) {
            if (z) {
                f2 = ov6Var3.d + ov6Var3.k;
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
        b63 b63Var = this.s;
        int[] iArr = b63Var.s;
        int[] iArr2 = b63Var.w;
        nnb nnbVar = b63Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (b63Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, nnbVar.getWidth(), nnbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - b63Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (b63Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (b63Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = nnbVar.getWidth();
            float height = nnbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Z1(b63Var.r, rectF, rectF2, rectF);
            float Y1 = bm.Y1(b63Var.r, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = b63Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(nnbVar.getWidth() / b63Var.y.i0, nnbVar.getHeight() / b63Var.y.j0);
        matrix.preConcat(b63Var.y.n0);
        matrix.preTranslate(nnbVar.getContentWidth() / f2, nnbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + bm.M(16.0f), ho4.w(getContainerHeight(), bm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? bm.m : 0.0f));
        if (z) {
            float f7 = b63Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = bm.i0;
                matrix.getValues(fArr);
                float[] fArr2 = bm.j0;
                matrix4.getValues(fArr2);
                bm.c2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-b63Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                hkb hkbVar = b63Var.y;
                int i = hkbVar.Q;
                ov6 ov6Var = hkbVar.m0;
                boolean z4 = ((i + (ov6Var != null ? ov6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = nnbVar.getContentWidth();
                float contentHeight = nnbVar.getContentHeight();
                ov6 ov6Var2 = b63Var.y.m0;
                if (ov6Var2 != null) {
                    f4 = ov6Var2.e;
                    f5 = ov6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float V1 = bm.V1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * V1, (-f9) * V1, f8 * V1, f9 * V1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                gn gnVar = b63Var.b;
                if (b63Var.E) {
                    p63 p63Var = b63Var.f.M;
                    if (p63Var != null) {
                        z2 = p63Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    ov6 ov6Var3 = b63Var.y.m0;
                    if (ov6Var3 != null) {
                    }
                    z3 = false;
                }
                float e = gnVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float f11 = ho4.f(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, f11);
                matrix.preSkew(0.0f, f11);
                matrix2.preTranslate((-nnbVar.getContentWidth()) / f3, (-nnbVar.getContentHeight()) / f3);
                matrix.preTranslate((-nnbVar.getContentWidth()) / f3, (-nnbVar.getContentHeight()) / f3);
                float f12 = b63Var.r;
                float[] fArr3 = bm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = bm.j0;
                matrix2.getValues(fArr4);
                bm.c2(fArr3, fArr4, f12, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = nnbVar.R;
                Matrix matrix7 = nnbVar.a0;
                if (nnbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(nnbVar.getContentWidth() / nnbVar.getWidth(), nnbVar.getContentHeight() / nnbVar.getHeight());
                    canvas2.concat(nnbVar.k0);
                    nnbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (nnbVar.a != null && nnbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(nnbVar.d.k0 / nnbVar.a.getWidth(), nnbVar.d.l0 / nnbVar.a.getHeight());
                    paint2.setAlpha(xw7.d4);
                    canvas2.drawBitmap(nnbVar.a, matrix7, paint2);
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
        gn gnVar2 = b63Var.b;
        if (b63Var.E) {
        }
        float e2 = gnVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float f112 = ho4.f(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, f112);
        matrix.preSkew(0.0f, f112);
        matrix2.preTranslate((-nnbVar.getContentWidth()) / f3, (-nnbVar.getContentHeight()) / f3);
        matrix.preTranslate((-nnbVar.getContentWidth()) / f3, (-nnbVar.getContentHeight()) / f3);
        float f122 = b63Var.r;
        float[] fArr32 = bm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = bm.j0;
        matrix2.getValues(fArr42);
        bm.c2(fArr32, fArr42, f122, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = nnbVar.R;
        Matrix matrix72 = nnbVar.a0;
        if (nnbVar.n == null) {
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

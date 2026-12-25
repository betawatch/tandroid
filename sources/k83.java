// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class k83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ l83 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k83(l83 l83Var, Context context) {
        super(context);
        this.s = l83Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? cn.m : 0.0f)) - this.s.f.H) - cn.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cn.M(32.0f);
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
        d17 d17Var;
        l83 l83Var = this.s;
        currentWidth = l83Var.getCurrentWidth();
        currentHeight = l83Var.getCurrentHeight();
        u83 u83Var = l83Var.x;
        int i = u83Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((u83Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (l83Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(u83Var.d, u83Var.e);
        float f6 = (u83Var.f / f3) * containerWidth;
        crb crbVar = l83Var.y;
        if (crbVar != null && (d17Var = crbVar.m0) != null) {
            if (z) {
                f = d17Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = u83Var.b;
        float f8 = u83Var.c;
        if (l83Var.H && z) {
            d17 d17Var2 = l83Var.y.m0;
            float f9 = d17Var2 == null ? 0.0f : !z2 ? d17Var2.a : d17Var2.b;
            f8 = d17Var2 == null ? 0.0f : !z2 ? d17Var2.b : d17Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        crb crbVar2 = l83Var.y;
        float f10 = crbVar2.Q + u83Var.g + i;
        d17 d17Var3 = crbVar2.m0;
        if (d17Var3 != null) {
            if (z) {
                f2 = d17Var3.d + d17Var3.k;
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
        l83 l83Var = this.s;
        int[] iArr = l83Var.s;
        int[] iArr2 = l83Var.w;
        jub jubVar = l83Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (l83Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, jubVar.getWidth(), jubVar.getHeight(), (int) (Math.min(1.0f, (1.0f - l83Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (l83Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (l83Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = jubVar.getWidth();
            float height = jubVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cn.Z1(l83Var.r, rectF, rectF2, rectF);
            float Y1 = cn.Y1(l83Var.r, cn.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = l83Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(jubVar.getWidth() / l83Var.y.i0, jubVar.getHeight() / l83Var.y.j0);
        matrix.preConcat(l83Var.y.n0);
        matrix.preTranslate(jubVar.getContentWidth() / f2, jubVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + cn.M(16.0f), pl4.x(getContainerHeight(), cn.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? cn.m : 0.0f));
        if (z) {
            float f7 = l83Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = cn.i0;
                matrix.getValues(fArr);
                float[] fArr2 = cn.j0;
                matrix4.getValues(fArr2);
                cn.c2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-l83Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                crb crbVar = l83Var.y;
                int i = crbVar.Q;
                d17 d17Var = crbVar.m0;
                boolean z4 = ((i + (d17Var != null ? d17Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = jubVar.getContentWidth();
                float contentHeight = jubVar.getContentHeight();
                d17 d17Var2 = l83Var.y.m0;
                if (d17Var2 != null) {
                    f4 = d17Var2.e;
                    f5 = d17Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float V1 = cn.V1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * V1, (-f9) * V1, f8 * V1, f9 * V1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                io ioVar = l83Var.b;
                if (l83Var.H) {
                    z83 z83Var = l83Var.f.P;
                    if (z83Var != null) {
                        z2 = z83Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    d17 d17Var3 = l83Var.y.m0;
                    if (d17Var3 != null) {
                    }
                    z3 = false;
                }
                float e = ioVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float h = pl4.h(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, h);
                matrix.preSkew(0.0f, h);
                matrix2.preTranslate((-jubVar.getContentWidth()) / f3, (-jubVar.getContentHeight()) / f3);
                matrix.preTranslate((-jubVar.getContentWidth()) / f3, (-jubVar.getContentHeight()) / f3);
                float f11 = l83Var.r;
                float[] fArr3 = cn.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = cn.j0;
                matrix2.getValues(fArr4);
                cn.c2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = jubVar.U;
                Matrix matrix7 = jubVar.d0;
                if (jubVar.n == null) {
                    canvas2.save();
                    canvas2.scale(jubVar.getContentWidth() / jubVar.getWidth(), jubVar.getContentHeight() / jubVar.getHeight());
                    canvas2.concat(jubVar.n0);
                    jubVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (jubVar.a != null && jubVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(jubVar.d.k0 / jubVar.a.getWidth(), jubVar.d.l0 / jubVar.a.getHeight());
                    paint2.setAlpha(v28.d4);
                    canvas2.drawBitmap(jubVar.a, matrix7, paint2);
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
        io ioVar2 = l83Var.b;
        if (l83Var.H) {
        }
        float e2 = ioVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float h2 = pl4.h(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, h2);
        matrix.preSkew(0.0f, h2);
        matrix2.preTranslate((-jubVar.getContentWidth()) / f3, (-jubVar.getContentHeight()) / f3);
        matrix.preTranslate((-jubVar.getContentWidth()) / f3, (-jubVar.getContentHeight()) / f3);
        float f112 = l83Var.r;
        float[] fArr32 = cn.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = cn.j0;
        matrix2.getValues(fArr42);
        cn.c2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = jubVar.U;
        Matrix matrix72 = jubVar.d0;
        if (jubVar.n == null) {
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

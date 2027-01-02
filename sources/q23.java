// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q23 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ r23 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q23(r23 r23Var, Context context) {
        super(context);
        this.s = r23Var;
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
        op6 op6Var;
        r23 r23Var = this.s;
        currentWidth = r23Var.getCurrentWidth();
        currentHeight = r23Var.getCurrentHeight();
        a33 a33Var = r23Var.x;
        int i = a33Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((a33Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (r23Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(a33Var.d, a33Var.e);
        float f6 = (a33Var.f / f3) * containerWidth;
        s5b s5bVar = r23Var.y;
        if (s5bVar != null && (op6Var = s5bVar.m0) != null) {
            if (z) {
                f = op6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = a33Var.b;
        float f8 = a33Var.c;
        if (r23Var.H && z) {
            op6 op6Var2 = r23Var.y.m0;
            float f9 = op6Var2 == null ? 0.0f : !z2 ? op6Var2.a : op6Var2.b;
            f8 = op6Var2 == null ? 0.0f : !z2 ? op6Var2.b : op6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        s5b s5bVar2 = r23Var.y;
        float f10 = s5bVar2.Q + a33Var.g + i;
        op6 op6Var3 = s5bVar2.m0;
        if (op6Var3 != null) {
            if (z) {
                f2 = op6Var3.d + op6Var3.k;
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
        r23 r23Var = this.s;
        int[] iArr = r23Var.s;
        int[] iArr2 = r23Var.w;
        u8b u8bVar = r23Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (r23Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, u8bVar.getWidth(), u8bVar.getHeight(), (int) (Math.min(1.0f, (1.0f - r23Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (r23Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (r23Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = u8bVar.getWidth();
            float height = u8bVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pm.Z1(r23Var.r, rectF, rectF2, rectF);
            float Y1 = pm.Y1(r23Var.r, pm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = r23Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(u8bVar.getWidth() / r23Var.y.i0, u8bVar.getHeight() / r23Var.y.j0);
        matrix.preConcat(r23Var.y.n0);
        matrix.preTranslate(u8bVar.getContentWidth() / f2, u8bVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + pm.M(16.0f), vd4.y(getContainerHeight(), pm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? pm.m : 0.0f));
        if (z) {
            float f7 = r23Var.r;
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
            matrix3.preRotate(-r23Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                s5b s5bVar = r23Var.y;
                int i = s5bVar.Q;
                op6 op6Var = s5bVar.m0;
                boolean z4 = ((i + (op6Var != null ? op6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = u8bVar.getContentWidth();
                float contentHeight = u8bVar.getContentHeight();
                op6 op6Var2 = r23Var.y.m0;
                if (op6Var2 != null) {
                    f4 = op6Var2.e;
                    f5 = op6Var2.f;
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
                un unVar = r23Var.b;
                if (r23Var.H) {
                    f33 f33Var = r23Var.f.P;
                    if (f33Var != null) {
                        z2 = f33Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    op6 op6Var3 = r23Var.y.m0;
                    if (op6Var3 != null) {
                    }
                    z3 = false;
                }
                float e = unVar.e(z3);
                float f10 = 1.0f - (e * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float g = vd4.g(1.0f, e, 4.0f * e, 0.25f);
                matrix2.preSkew(0.0f, g);
                matrix.preSkew(0.0f, g);
                matrix2.preTranslate((-u8bVar.getContentWidth()) / f3, (-u8bVar.getContentHeight()) / f3);
                matrix.preTranslate((-u8bVar.getContentWidth()) / f3, (-u8bVar.getContentHeight()) / f3);
                float f11 = r23Var.r;
                float[] fArr3 = pm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = pm.j0;
                matrix2.getValues(fArr4);
                pm.c2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = u8bVar.U;
                Matrix matrix7 = u8bVar.d0;
                if (u8bVar.n == null) {
                    canvas2.save();
                    canvas2.scale(u8bVar.getContentWidth() / u8bVar.getWidth(), u8bVar.getContentHeight() / u8bVar.getHeight());
                    canvas2.concat(u8bVar.n0);
                    u8bVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (u8bVar.a != null && u8bVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(u8bVar.d.k0 / u8bVar.a.getWidth(), u8bVar.d.l0 / u8bVar.a.getHeight());
                    paint2.setAlpha(jq7.d4);
                    canvas2.drawBitmap(u8bVar.a, matrix7, paint2);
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
        un unVar2 = r23Var.b;
        if (r23Var.H) {
        }
        float e2 = unVar2.e(z3);
        float f102 = 1.0f - (e2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float g2 = vd4.g(1.0f, e2, 4.0f * e2, 0.25f);
        matrix2.preSkew(0.0f, g2);
        matrix.preSkew(0.0f, g2);
        matrix2.preTranslate((-u8bVar.getContentWidth()) / f3, (-u8bVar.getContentHeight()) / f3);
        matrix.preTranslate((-u8bVar.getContentWidth()) / f3, (-u8bVar.getContentHeight()) / f3);
        float f112 = r23Var.r;
        float[] fArr32 = pm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = pm.j0;
        matrix2.getValues(fArr42);
        pm.c2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = u8bVar.U;
        Matrix matrix72 = u8bVar.d0;
        if (u8bVar.n == null) {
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

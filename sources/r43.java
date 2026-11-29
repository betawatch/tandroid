// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class r43 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ s43 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r43(s43 s43Var, Context context) {
        super(context);
        this.s = s43Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? hm.m : 0.0f)) - this.s.f.E) - hm.L(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - hm.L(32.0f);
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
        dq6 dq6Var;
        s43 s43Var = this.s;
        currentWidth = s43Var.getCurrentWidth();
        currentHeight = s43Var.getCurrentHeight();
        b53 b53Var = s43Var.x;
        int i = b53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((b53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (s43Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(b53Var.d, b53Var.e);
        float f6 = (b53Var.f / f3) * containerWidth;
        zab zabVar = s43Var.y;
        if (zabVar != null && (dq6Var = zabVar.m0) != null) {
            if (z) {
                f = dq6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = b53Var.b;
        float f8 = b53Var.c;
        if (s43Var.E && z) {
            dq6 dq6Var2 = s43Var.y.m0;
            float f9 = dq6Var2 == null ? 0.0f : !z2 ? dq6Var2.a : dq6Var2.b;
            f8 = dq6Var2 == null ? 0.0f : !z2 ? dq6Var2.b : dq6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        zab zabVar2 = s43Var.y;
        float f10 = zabVar2.Q + b53Var.g + i;
        dq6 dq6Var3 = zabVar2.m0;
        if (dq6Var3 != null) {
            if (z) {
                f2 = dq6Var3.d + dq6Var3.k;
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
        s43 s43Var = this.s;
        int[] iArr = s43Var.s;
        int[] iArr2 = s43Var.w;
        heb hebVar = s43Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (s43Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, hebVar.getWidth(), hebVar.getHeight(), (int) (Math.min(1.0f, (1.0f - s43Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (s43Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (s43Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = hebVar.getWidth();
            float height = hebVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = hm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            hm.X1(rectF, rectF2, s43Var.r, rectF);
            float U1 = hm.U1(s43Var.r, hm.L(12.0f), 0);
            this.b.addRoundRect(rectF, U1, U1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = s43Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(hebVar.getWidth() / s43Var.y.i0, hebVar.getHeight() / s43Var.y.j0);
        matrix.preConcat(s43Var.y.n0);
        matrix.preTranslate(hebVar.getContentWidth() / f2, hebVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + hm.L(16.0f), te4.e(getContainerHeight(), hm.L(32.0f), f2, !(getContext() instanceof BubbleActivity) ? hm.m : 0.0f));
        if (z) {
            float f7 = s43Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = hm.h0;
                matrix.getValues(fArr);
                float[] fArr2 = hm.i0;
                matrix4.getValues(fArr2);
                hm.Y1(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-s43Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                zab zabVar = s43Var.y;
                int i = zabVar.Q;
                dq6 dq6Var = zabVar.m0;
                boolean z4 = ((i + (dq6Var != null ? dq6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = hebVar.getContentWidth();
                float contentHeight = hebVar.getContentHeight();
                dq6 dq6Var2 = s43Var.y.m0;
                if (dq6Var2 != null) {
                    f4 = dq6Var2.e;
                    f5 = dq6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float R1 = hm.R1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * R1, (-f9) * R1, f8 * R1, f9 * R1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                mn mnVar = s43Var.b;
                if (s43Var.E) {
                    g53 g53Var = s43Var.f.M;
                    if (g53Var != null) {
                        z2 = g53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    dq6 dq6Var3 = s43Var.y.m0;
                    if (dq6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = mnVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = te4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-hebVar.getContentWidth()) / f3, (-hebVar.getContentHeight()) / f3);
                matrix.preTranslate((-hebVar.getContentWidth()) / f3, (-hebVar.getContentHeight()) / f3);
                float f11 = s43Var.r;
                float[] fArr3 = hm.h0;
                matrix.getValues(fArr3);
                float[] fArr4 = hm.i0;
                matrix2.getValues(fArr4);
                hm.Y1(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = hebVar.R;
                Matrix matrix7 = hebVar.a0;
                if (hebVar.n == null) {
                    canvas2.save();
                    canvas2.scale(hebVar.getContentWidth() / hebVar.getWidth(), hebVar.getContentHeight() / hebVar.getHeight());
                    canvas2.concat(hebVar.k0);
                    hebVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (hebVar.a != null && hebVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(hebVar.d.k0 / hebVar.a.getWidth(), hebVar.d.l0 / hebVar.a.getHeight());
                    paint2.setAlpha(op7.d4);
                    canvas2.drawBitmap(hebVar.a, matrix7, paint2);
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
        mn mnVar2 = s43Var.b;
        if (s43Var.E) {
        }
        float d2 = mnVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = te4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-hebVar.getContentWidth()) / f3, (-hebVar.getContentHeight()) / f3);
        matrix.preTranslate((-hebVar.getContentWidth()) / f3, (-hebVar.getContentHeight()) / f3);
        float f112 = s43Var.r;
        float[] fArr32 = hm.h0;
        matrix.getValues(fArr32);
        float[] fArr42 = hm.i0;
        matrix2.getValues(fArr42);
        hm.Y1(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = hebVar.R;
        Matrix matrix72 = hebVar.a0;
        if (hebVar.n == null) {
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

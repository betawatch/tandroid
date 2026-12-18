// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class i73 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ j73 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i73(j73 j73Var, Context context) {
        super(context);
        this.s = j73Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? cm.m : 0.0f)) - this.s.f.H) - cm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cm.M(32.0f);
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
        h07 h07Var;
        j73 j73Var = this.s;
        currentWidth = j73Var.getCurrentWidth();
        currentHeight = j73Var.getCurrentHeight();
        s73 s73Var = j73Var.x;
        int i = s73Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((s73Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (j73Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(s73Var.d, s73Var.e);
        float f6 = (s73Var.f / f3) * containerWidth;
        aqb aqbVar = j73Var.y;
        if (aqbVar != null && (h07Var = aqbVar.m0) != null) {
            if (z) {
                f = h07Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = s73Var.b;
        float f8 = s73Var.c;
        if (j73Var.H && z) {
            h07 h07Var2 = j73Var.y.m0;
            float f9 = h07Var2 == null ? 0.0f : !z2 ? h07Var2.a : h07Var2.b;
            f8 = h07Var2 == null ? 0.0f : !z2 ? h07Var2.b : h07Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        aqb aqbVar2 = j73Var.y;
        float f10 = aqbVar2.Q + s73Var.g + i;
        h07 h07Var3 = aqbVar2.m0;
        if (h07Var3 != null) {
            if (z) {
                f2 = h07Var3.d + h07Var3.k;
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
        j73 j73Var = this.s;
        int[] iArr = j73Var.s;
        int[] iArr2 = j73Var.w;
        gtb gtbVar = j73Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (j73Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, gtbVar.getWidth(), gtbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - j73Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (j73Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (j73Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = gtbVar.getWidth();
            float height = gtbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cm.Y1(j73Var.r, rectF, rectF2, rectF);
            float X1 = cm.X1(j73Var.r, cm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = j73Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(gtbVar.getWidth() / j73Var.y.i0, gtbVar.getHeight() / j73Var.y.j0);
        matrix.preConcat(j73Var.y.n0);
        matrix.preTranslate(gtbVar.getContentWidth() / f2, gtbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + cm.M(16.0f), nk4.x(getContainerHeight(), cm.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? cm.m : 0.0f));
        if (z) {
            float f7 = j73Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = cm.i0;
                matrix.getValues(fArr);
                float[] fArr2 = cm.j0;
                matrix4.getValues(fArr2);
                cm.b2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-j73Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                aqb aqbVar = j73Var.y;
                int i = aqbVar.Q;
                h07 h07Var = aqbVar.m0;
                boolean z4 = ((i + (h07Var != null ? h07Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = gtbVar.getContentWidth();
                float contentHeight = gtbVar.getContentHeight();
                h07 h07Var2 = j73Var.y.m0;
                if (h07Var2 != null) {
                    f4 = h07Var2.e;
                    f5 = h07Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float U1 = cm.U1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * U1, (-f9) * U1, f8 * U1, f9 * U1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                hn hnVar = j73Var.b;
                if (j73Var.H) {
                    x73 x73Var = j73Var.f.P;
                    if (x73Var != null) {
                        z2 = x73Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    h07 h07Var3 = j73Var.y.m0;
                    if (h07Var3 != null) {
                    }
                    z3 = false;
                }
                float d = hnVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float h = nk4.h(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, h);
                matrix.preSkew(0.0f, h);
                matrix2.preTranslate((-gtbVar.getContentWidth()) / f3, (-gtbVar.getContentHeight()) / f3);
                matrix.preTranslate((-gtbVar.getContentWidth()) / f3, (-gtbVar.getContentHeight()) / f3);
                float f11 = j73Var.r;
                float[] fArr3 = cm.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = cm.j0;
                matrix2.getValues(fArr4);
                cm.b2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = gtbVar.U;
                Matrix matrix7 = gtbVar.d0;
                if (gtbVar.n == null) {
                    canvas2.save();
                    canvas2.scale(gtbVar.getContentWidth() / gtbVar.getWidth(), gtbVar.getContentHeight() / gtbVar.getHeight());
                    canvas2.concat(gtbVar.n0);
                    gtbVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (gtbVar.a != null && gtbVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(gtbVar.d.k0 / gtbVar.a.getWidth(), gtbVar.d.l0 / gtbVar.a.getHeight());
                    paint2.setAlpha(v18.d4);
                    canvas2.drawBitmap(gtbVar.a, matrix7, paint2);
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
        hn hnVar2 = j73Var.b;
        if (j73Var.H) {
        }
        float d2 = hnVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float h2 = nk4.h(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, h2);
        matrix.preSkew(0.0f, h2);
        matrix2.preTranslate((-gtbVar.getContentWidth()) / f3, (-gtbVar.getContentHeight()) / f3);
        matrix.preTranslate((-gtbVar.getContentWidth()) / f3, (-gtbVar.getContentHeight()) / f3);
        float f112 = j73Var.r;
        float[] fArr32 = cm.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = cm.j0;
        matrix2.getValues(fArr42);
        cm.b2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = gtbVar.U;
        Matrix matrix72 = gtbVar.d0;
        if (gtbVar.n == null) {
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

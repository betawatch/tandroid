// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class j53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ k53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j53(k53 k53Var, Context context) {
        super(context);
        this.s = k53Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? ol.m : 0.0f)) - this.s.f.E) - ol.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - ol.M(32.0f);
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
        ds6 ds6Var;
        k53 k53Var = this.s;
        currentWidth = k53Var.getCurrentWidth();
        currentHeight = k53Var.getCurrentHeight();
        t53 t53Var = k53Var.x;
        int i = t53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((t53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (k53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(t53Var.d, t53Var.e);
        float f6 = (t53Var.f / f3) * containerWidth;
        wdb wdbVar = k53Var.y;
        if (wdbVar != null && (ds6Var = wdbVar.m0) != null) {
            if (z) {
                f = ds6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = t53Var.b;
        float f8 = t53Var.c;
        if (k53Var.E && z) {
            ds6 ds6Var2 = k53Var.y.m0;
            float f9 = ds6Var2 == null ? 0.0f : !z2 ? ds6Var2.a : ds6Var2.b;
            f8 = ds6Var2 == null ? 0.0f : !z2 ? ds6Var2.b : ds6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        wdb wdbVar2 = k53Var.y;
        float f10 = wdbVar2.Q + t53Var.g + i;
        ds6 ds6Var3 = wdbVar2.m0;
        if (ds6Var3 != null) {
            if (z) {
                f2 = ds6Var3.d + ds6Var3.k;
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
        k53 k53Var = this.s;
        int[] iArr = k53Var.s;
        int[] iArr2 = k53Var.w;
        dhb dhbVar = k53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (k53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, dhbVar.getWidth(), dhbVar.getHeight(), (int) (Math.min(1.0f, (1.0f - k53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (k53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (k53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = dhbVar.getWidth();
            float height = dhbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            ol.W1(k53Var.r, rectF, rectF2, rectF);
            float V1 = ol.V1(k53Var.r, ol.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = k53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(dhbVar.getWidth() / k53Var.y.i0, dhbVar.getHeight() / k53Var.y.j0);
        matrix.preConcat(k53Var.y.n0);
        matrix.preTranslate(dhbVar.getContentWidth() / f2, dhbVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + ol.M(16.0f), jg4.e(getContainerHeight(), ol.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? ol.m : 0.0f));
        if (z) {
            float f7 = k53Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = ol.h0;
                matrix.getValues(fArr);
                float[] fArr2 = ol.i0;
                matrix4.getValues(fArr2);
                ol.Z1(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-k53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                wdb wdbVar = k53Var.y;
                int i = wdbVar.Q;
                ds6 ds6Var = wdbVar.m0;
                boolean z4 = ((i + (ds6Var != null ? ds6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = dhbVar.getContentWidth();
                float contentHeight = dhbVar.getContentHeight();
                ds6 ds6Var2 = k53Var.y.m0;
                if (ds6Var2 != null) {
                    f4 = ds6Var2.e;
                    f5 = ds6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float S1 = ol.S1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * S1, (-f9) * S1, f8 * S1, f9 * S1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                tm tmVar = k53Var.b;
                if (k53Var.E) {
                    y53 y53Var = k53Var.f.M;
                    if (y53Var != null) {
                        z2 = y53Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    ds6 ds6Var3 = k53Var.y.m0;
                    if (ds6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = tmVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = jg4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
                matrix.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
                float f11 = k53Var.r;
                float[] fArr3 = ol.h0;
                matrix.getValues(fArr3);
                float[] fArr4 = ol.i0;
                matrix2.getValues(fArr4);
                ol.Z1(fArr3, fArr4, f11, fArr4);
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
        tm tmVar2 = k53Var.b;
        if (k53Var.E) {
        }
        float d2 = tmVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = jg4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
        matrix.preTranslate((-dhbVar.getContentWidth()) / f3, (-dhbVar.getContentHeight()) / f3);
        float f112 = k53Var.r;
        float[] fArr32 = ol.h0;
        matrix.getValues(fArr32);
        float[] fArr42 = ol.i0;
        matrix2.getValues(fArr42);
        ol.Z1(fArr32, fArr42, f112, fArr42);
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

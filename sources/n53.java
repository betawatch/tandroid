// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class n53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final Matrix d;
    public final Matrix e;
    public final Matrix f;
    public final Matrix h;
    public final Matrix n;
    public final Matrix r;
    public final /* synthetic */ o53 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n53(o53 o53Var, Context context) {
        super(context);
        this.s = o53Var;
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
        return ((getHeight() - (!(getContext() instanceof BubbleActivity) ? ul.m : 0.0f)) - this.s.f.E) - ul.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - ul.M(32.0f);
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
        us6 us6Var;
        o53 o53Var = this.s;
        currentWidth = o53Var.getCurrentWidth();
        currentHeight = o53Var.getCurrentHeight();
        x53 x53Var = o53Var.x;
        int i = x53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        float f3 = ((x53Var.l - 1.0f) * (z ? 1.0f : 0.0f)) + 1.0f;
        float f4 = currentWidth;
        float containerWidth = getContainerWidth() / f4;
        float f5 = currentHeight;
        if (containerWidth * f5 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f5;
        }
        boolean z2 = (o53Var.y.Q / 90) % 2 == 1;
        matrix.preTranslate(x53Var.d, x53Var.e);
        float f6 = (x53Var.f / f3) * containerWidth;
        ufb ufbVar = o53Var.y;
        if (ufbVar != null && (us6Var = ufbVar.m0) != null) {
            if (z) {
                f = us6Var.c;
            }
            f = f6;
        }
        matrix.preScale(f, f);
        float f7 = x53Var.b;
        float f8 = x53Var.c;
        if (o53Var.E && z) {
            us6 us6Var2 = o53Var.y.m0;
            float f9 = us6Var2 == null ? 0.0f : !z2 ? us6Var2.a : us6Var2.b;
            f8 = us6Var2 == null ? 0.0f : !z2 ? us6Var2.b : us6Var2.a;
            f7 = f9;
        }
        matrix.preTranslate(f7 * f4, f8 * f5);
        ufb ufbVar2 = o53Var.y;
        float f10 = ufbVar2.Q + x53Var.g + i;
        us6 us6Var3 = ufbVar2.m0;
        if (us6Var3 != null) {
            if (z) {
                f2 = us6Var3.d + us6Var3.k;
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
        o53 o53Var = this.s;
        int[] iArr = o53Var.s;
        int[] iArr2 = o53Var.w;
        zib zibVar = o53Var.a;
        if (!z) {
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
        } else {
            if (o53Var.r >= 1.0f) {
                return;
            }
            f = 255.0f;
            f2 = 2.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, zibVar.getWidth(), zibVar.getHeight(), (int) (Math.min(1.0f, (1.0f - o53Var.r) * 2.0f) * 255.0f), 31);
            canvas2.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
        }
        canvas2.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (o53Var.r * f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (o53Var.r < 1.0f && !z) {
            this.b.rewind();
            float width = zibVar.getWidth();
            float height = zibVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = ul.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            ul.X1(o53Var.r, rectF, rectF2, rectF);
            float W1 = ul.W1(o53Var.r, ul.M(12.0f), 0);
            this.b.addRoundRect(rectF, W1, W1, Path.Direction.CW);
            canvas2.clipPath(this.b);
        }
        float f6 = o53Var.r;
        Matrix matrix = this.f;
        matrix.reset();
        Matrix matrix2 = this.h;
        matrix2.reset();
        matrix.preTranslate(-iArr[0], -iArr[1]);
        matrix.preTranslate(iArr2[0], iArr2[1]);
        matrix.preScale(zibVar.getWidth() / o53Var.y.i0, zibVar.getHeight() / o53Var.y.j0);
        matrix.preConcat(o53Var.y.n0);
        matrix.preTranslate(zibVar.getContentWidth() / f2, zibVar.getContentHeight() / f2);
        matrix2.preTranslate((getContainerWidth() / f2) + ul.M(16.0f), xg4.e(getContainerHeight(), ul.M(32.0f), f2, !(getContext() instanceof BubbleActivity) ? ul.m : 0.0f));
        if (z) {
            float f7 = o53Var.r;
            Matrix matrix3 = this.n;
            Matrix matrix4 = this.d;
            f3 = f2;
            if (matrix4 != null) {
                float[] fArr = ul.i0;
                matrix.getValues(fArr);
                float[] fArr2 = ul.j0;
                matrix4.getValues(fArr2);
                ul.a2(fArr, fArr2, f7, fArr2);
                matrix3.setValues(fArr2);
            }
            matrix3.preRotate(-o53Var.y.Q);
            Matrix matrix5 = this.r;
            if (matrix3.invert(matrix5)) {
                ufb ufbVar = o53Var.y;
                int i = ufbVar.Q;
                us6 us6Var = ufbVar.m0;
                boolean z4 = ((i + (us6Var != null ? us6Var.k : 0)) / 90) % 2 == 1;
                float contentWidth = zibVar.getContentWidth();
                float contentHeight = zibVar.getContentHeight();
                us6 us6Var2 = o53Var.y.m0;
                if (us6Var2 != null) {
                    f4 = us6Var2.e;
                    f5 = us6Var2.f;
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                float f8 = ((z4 ? contentHeight : contentWidth) * f4) / f3;
                if (!z4) {
                    contentWidth = contentHeight;
                }
                float f9 = (contentWidth * f5) / f3;
                float T1 = ul.T1(1.0f, 4.0f, f6);
                canvas2.concat(matrix3);
                canvas2.clipRect((-f8) * T1, (-f9) * T1, f8 * T1, f9 * T1);
                canvas2.concat(matrix5);
                z2 = true;
                a(matrix, z2);
                a(matrix2, false);
                zm zmVar = o53Var.b;
                if (o53Var.E) {
                    c63 c63Var = o53Var.f.M;
                    if (c63Var != null) {
                        z2 = c63Var.j;
                        z3 = z2;
                    }
                    z3 = false;
                } else {
                    us6 us6Var3 = o53Var.y.m0;
                    if (us6Var3 != null) {
                    }
                    z3 = false;
                }
                float d = zmVar.d(z3);
                float f10 = 1.0f - (d * f3);
                matrix2.preScale(f10, 1.0f);
                matrix.preScale(f10, 1.0f);
                float z5 = xg4.z(1.0f, d, 4.0f * d, 0.25f);
                matrix2.preSkew(0.0f, z5);
                matrix.preSkew(0.0f, z5);
                matrix2.preTranslate((-zibVar.getContentWidth()) / f3, (-zibVar.getContentHeight()) / f3);
                matrix.preTranslate((-zibVar.getContentWidth()) / f3, (-zibVar.getContentHeight()) / f3);
                float f11 = o53Var.r;
                float[] fArr3 = ul.i0;
                matrix.getValues(fArr3);
                float[] fArr4 = ul.j0;
                matrix2.getValues(fArr4);
                ul.a2(fArr3, fArr4, f11, fArr4);
                Matrix matrix6 = this.e;
                matrix6.setValues(fArr4);
                canvas2.concat(matrix6);
                Paint paint2 = zibVar.R;
                Matrix matrix7 = zibVar.a0;
                if (zibVar.n == null) {
                    canvas2.save();
                    canvas2.scale(zibVar.getContentWidth() / zibVar.getWidth(), zibVar.getContentHeight() / zibVar.getHeight());
                    canvas2.concat(zibVar.k0);
                    zibVar.n.draw(canvas2);
                    canvas2.restore();
                } else if (zibVar.a != null && zibVar.d != null) {
                    matrix7.reset();
                    matrix7.preScale(zibVar.d.k0 / zibVar.a.getWidth(), zibVar.d.l0 / zibVar.a.getHeight());
                    paint2.setAlpha(yt7.d4);
                    canvas2.drawBitmap(zibVar.a, matrix7, paint2);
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
        zm zmVar2 = o53Var.b;
        if (o53Var.E) {
        }
        float d2 = zmVar2.d(z3);
        float f102 = 1.0f - (d2 * f3);
        matrix2.preScale(f102, 1.0f);
        matrix.preScale(f102, 1.0f);
        float z52 = xg4.z(1.0f, d2, 4.0f * d2, 0.25f);
        matrix2.preSkew(0.0f, z52);
        matrix.preSkew(0.0f, z52);
        matrix2.preTranslate((-zibVar.getContentWidth()) / f3, (-zibVar.getContentHeight()) / f3);
        matrix.preTranslate((-zibVar.getContentWidth()) / f3, (-zibVar.getContentHeight()) / f3);
        float f112 = o53Var.r;
        float[] fArr32 = ul.i0;
        matrix.getValues(fArr32);
        float[] fArr42 = ul.j0;
        matrix2.getValues(fArr42);
        ul.a2(fArr32, fArr42, f112, fArr42);
        Matrix matrix62 = this.e;
        matrix62.setValues(fArr42);
        canvas2.concat(matrix62);
        Paint paint22 = zibVar.R;
        Matrix matrix72 = zibVar.a0;
        if (zibVar.n == null) {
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

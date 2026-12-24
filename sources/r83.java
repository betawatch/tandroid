// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class r83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ s83 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r83(s83 s83Var, Context context) {
        super(context);
        this.d = s83Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        k83 k83Var = this.d.h;
        return ((getHeight() - (k83Var.I + (!z ? cn.m : 0))) - k83Var.H) - cn.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cn.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        s17 s17Var;
        float f;
        float f2;
        float f3;
        float f4;
        s83 s83Var = this.d;
        k83 k83Var = s83Var.h;
        int[] iArr = s83Var.y;
        ivb ivbVar = s83Var.a;
        if (s83Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (s83Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (s83Var.s < 1.0f) {
            this.b.rewind();
            float width = ivbVar.getWidth();
            float height = ivbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = s83Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cn.Z1(s83Var.s, rectF, rectF2, rectF);
            float Y1 = cn.Y1(s83Var.s, cn.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = s83Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = s83Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (s83Var.I) {
                s83Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            s17 s17Var2 = s83Var.b.M0;
            if (s17Var2 != null) {
                f4 = s17Var2.e;
                f3 = s17Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = cn.V1(1.0f, (s83Var.b.getScaleX() * (r9.getWidth() / f4)) / ivbVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(s83Var.b.getRotation() * f6);
            canvas.translate(((s83Var.b.getContentWidth() * f4) / 2.0f) * f6, ((s83Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + cn.M(16.0f)) * f5, (((getContainerHeight() + cn.M(32.0f)) / 2.0f) + k83Var.I + (!(getContext() instanceof BubbleActivity) ? cn.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = s83Var.b.getContentWidth();
            float contentHeight = s83Var.b.getContentHeight();
            s17 s17Var3 = s83Var.b.M0;
            if (s17Var3 != null) {
                f2 = s17Var3.e;
                f = s17Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (cn.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (cn.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = cn.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = s83Var.getCurrentWidth();
        w83 w83Var = s83Var.H;
        currentHeight = s83Var.getCurrentHeight();
        int i = w83Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = rl4.z(w83Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(w83Var.d * 1.0f, w83Var.e * 1.0f);
        float f9 = (w83Var.f / z2) * containerWidth;
        sq8 sq8Var = s83Var.b;
        float V15 = (sq8Var == null || (s17Var = sq8Var.M0) == null) ? cn.V1(1.0f, f9, f5) : cn.V1(s17Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(w83Var.b * f7 * 1.0f, w83Var.c * f8 * 1.0f);
        float f10 = s83Var.d.f(false, i) + s83Var.b.getOrientation() + w83Var.g;
        s17 s17Var4 = s83Var.b.M0;
        canvas.rotate(s17Var4 == null ? cn.V1(0.0f, f10, s83Var.s) : cn.V1(s17Var4.d + s17Var4.k, f10, s83Var.s));
        canvas.rotate(s83Var.b.getOrientation());
        io ioVar = s83Var.c;
        if (s83Var.I) {
            s17 s17Var5 = s83Var.b.M0;
            if (s17Var5 != null && s17Var5.l) {
                z = true;
            }
            z = false;
        } else {
            b93 b93Var = k83Var.P;
            if (b93Var != null) {
                z = b93Var.j;
            }
            z = false;
        }
        canvas.scale(cn.V1(1.0f, -1.0f, ioVar.e(z)), 1.0f);
        canvas.translate((-s83Var.b.getContentWidth()) / 2.0f, (-s83Var.b.getContentHeight()) / 2.0f);
        sq8 sq8Var2 = s83Var.b;
        Paint paint2 = sq8Var2.K0;
        Bitmap bitmap = sq8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(j38.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

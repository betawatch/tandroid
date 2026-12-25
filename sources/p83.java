// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class p83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ q83 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p83(q83 q83Var, Context context) {
        super(context);
        this.d = q83Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        i83 i83Var = this.d.h;
        return ((getHeight() - (i83Var.I + (!z ? cn.m : 0))) - i83Var.H) - cn.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cn.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        d17 d17Var;
        float f;
        float f2;
        float f3;
        float f4;
        q83 q83Var = this.d;
        i83 i83Var = q83Var.h;
        int[] iArr = q83Var.y;
        jub jubVar = q83Var.a;
        if (q83Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (q83Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (q83Var.s < 1.0f) {
            this.b.rewind();
            float width = jubVar.getWidth();
            float height = jubVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = q83Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cn.Z1(q83Var.s, rectF, rectF2, rectF);
            float Y1 = cn.Y1(q83Var.s, cn.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = q83Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = q83Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (q83Var.I) {
                q83Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            d17 d17Var2 = q83Var.b.M0;
            if (d17Var2 != null) {
                f4 = d17Var2.e;
                f3 = d17Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = cn.V1(1.0f, (q83Var.b.getScaleX() * (r9.getWidth() / f4)) / jubVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(q83Var.b.getRotation() * f6);
            canvas.translate(((q83Var.b.getContentWidth() * f4) / 2.0f) * f6, ((q83Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + cn.M(16.0f)) * f5, (((getContainerHeight() + cn.M(32.0f)) / 2.0f) + i83Var.I + (!(getContext() instanceof BubbleActivity) ? cn.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = q83Var.b.getContentWidth();
            float contentHeight = q83Var.b.getContentHeight();
            d17 d17Var3 = q83Var.b.M0;
            if (d17Var3 != null) {
                f2 = d17Var3.e;
                f = d17Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (cn.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (cn.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = cn.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = q83Var.getCurrentWidth();
        u83 u83Var = q83Var.H;
        currentHeight = q83Var.getCurrentHeight();
        int i = u83Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = pl4.z(u83Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(u83Var.d * 1.0f, u83Var.e * 1.0f);
        float f9 = (u83Var.f / z2) * containerWidth;
        sp8 sp8Var = q83Var.b;
        float V15 = (sp8Var == null || (d17Var = sp8Var.M0) == null) ? cn.V1(1.0f, f9, f5) : cn.V1(d17Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(u83Var.b * f7 * 1.0f, u83Var.c * f8 * 1.0f);
        float f10 = q83Var.d.f(false, i) + q83Var.b.getOrientation() + u83Var.g;
        d17 d17Var4 = q83Var.b.M0;
        canvas.rotate(d17Var4 == null ? cn.V1(0.0f, f10, q83Var.s) : cn.V1(d17Var4.d + d17Var4.k, f10, q83Var.s));
        canvas.rotate(q83Var.b.getOrientation());
        io ioVar = q83Var.c;
        if (q83Var.I) {
            d17 d17Var5 = q83Var.b.M0;
            if (d17Var5 != null && d17Var5.l) {
                z = true;
            }
            z = false;
        } else {
            z83 z83Var = i83Var.P;
            if (z83Var != null) {
                z = z83Var.j;
            }
            z = false;
        }
        canvas.scale(cn.V1(1.0f, -1.0f, ioVar.e(z)), 1.0f);
        canvas.translate((-q83Var.b.getContentWidth()) / 2.0f, (-q83Var.b.getContentHeight()) / 2.0f);
        sp8 sp8Var2 = q83Var.b;
        Paint paint2 = sp8Var2.K0;
        Bitmap bitmap = sp8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(v28.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

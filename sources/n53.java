// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class n53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ o53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n53(o53 o53Var, Context context) {
        super(context);
        this.d = o53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        g53 g53Var = this.d.h;
        return ((getHeight() - (g53Var.I + (!z ? nm.m : 0))) - g53Var.H) - nm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - nm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        tv6 tv6Var;
        float f;
        float f2;
        float f3;
        float f4;
        o53 o53Var = this.d;
        g53 g53Var = o53Var.h;
        int[] iArr = o53Var.y;
        hlb hlbVar = o53Var.a;
        if (o53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (o53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (o53Var.s < 1.0f) {
            this.b.rewind();
            float width = hlbVar.getWidth();
            float height = hlbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = o53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            nm.Z1(o53Var.s, rectF, rectF2, rectF);
            float Y1 = nm.Y1(o53Var.s, nm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = o53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = o53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (o53Var.I) {
                o53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            tv6 tv6Var2 = o53Var.b.M0;
            if (tv6Var2 != null) {
                f4 = tv6Var2.e;
                f3 = tv6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = nm.V1(1.0f, (o53Var.b.getScaleX() * (r9.getWidth() / f4)) / hlbVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(o53Var.b.getRotation() * f6);
            canvas.translate(((o53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((o53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + nm.M(16.0f)) * f5, (((getContainerHeight() + nm.M(32.0f)) / 2.0f) + g53Var.I + (!(getContext() instanceof BubbleActivity) ? nm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = o53Var.b.getContentWidth();
            float contentHeight = o53Var.b.getContentHeight();
            tv6 tv6Var3 = o53Var.b.M0;
            if (tv6Var3 != null) {
                f2 = tv6Var3.e;
                f = tv6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (nm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (nm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = nm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = o53Var.getCurrentWidth();
        s53 s53Var = o53Var.H;
        currentHeight = o53Var.getCurrentHeight();
        int i = s53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = sh4.z(s53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(s53Var.d * 1.0f, s53Var.e * 1.0f);
        float f9 = (s53Var.f / z2) * containerWidth;
        wj8 wj8Var = o53Var.b;
        float V15 = (wj8Var == null || (tv6Var = wj8Var.M0) == null) ? nm.V1(1.0f, f9, f5) : nm.V1(tv6Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(s53Var.b * f7 * 1.0f, s53Var.c * f8 * 1.0f);
        float f10 = o53Var.d.f(false, i) + o53Var.b.getOrientation() + s53Var.g;
        tv6 tv6Var4 = o53Var.b.M0;
        canvas.rotate(tv6Var4 == null ? nm.V1(0.0f, f10, o53Var.s) : nm.V1(tv6Var4.d + tv6Var4.k, f10, o53Var.s));
        canvas.rotate(o53Var.b.getOrientation());
        sn snVar = o53Var.c;
        if (o53Var.I) {
            tv6 tv6Var5 = o53Var.b.M0;
            if (tv6Var5 != null && tv6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            x53 x53Var = g53Var.P;
            if (x53Var != null) {
                z = x53Var.j;
            }
            z = false;
        }
        canvas.scale(nm.V1(1.0f, -1.0f, snVar.e(z)), 1.0f);
        canvas.translate((-o53Var.b.getContentWidth()) / 2.0f, (-o53Var.b.getContentHeight()) / 2.0f);
        wj8 wj8Var2 = o53Var.b;
        Paint paint2 = wj8Var2.K0;
        Bitmap bitmap = wj8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(ex7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

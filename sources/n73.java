// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class n73 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ o73 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n73(o73 o73Var, Context context) {
        super(context);
        this.d = o73Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        g73 g73Var = this.d.h;
        return ((getHeight() - (g73Var.I + (!z ? cm.m : 0))) - g73Var.H) - cm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        h07 h07Var;
        float f;
        float f2;
        float f3;
        float f4;
        o73 o73Var = this.d;
        g73 g73Var = o73Var.h;
        int[] iArr = o73Var.y;
        gtb gtbVar = o73Var.a;
        if (o73Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (o73Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (o73Var.s < 1.0f) {
            this.b.rewind();
            float width = gtbVar.getWidth();
            float height = gtbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = o73Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cm.Y1(o73Var.s, rectF, rectF2, rectF);
            float X1 = cm.X1(o73Var.s, cm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = o73Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = o73Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (o73Var.I) {
                o73Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            h07 h07Var2 = o73Var.b.M0;
            if (h07Var2 != null) {
                f4 = h07Var2.e;
                f3 = h07Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U1 = cm.U1(1.0f, (o73Var.b.getScaleX() * (r9.getWidth() / f4)) / gtbVar.getWidth(), f6);
            canvas.scale(U1, U1);
            canvas.rotate(o73Var.b.getRotation() * f6);
            canvas.translate(((o73Var.b.getContentWidth() * f4) / 2.0f) * f6, ((o73Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + cm.M(16.0f)) * f5, (((getContainerHeight() + cm.M(32.0f)) / 2.0f) + g73Var.I + (!(getContext() instanceof BubbleActivity) ? cm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = o73Var.b.getContentWidth();
            float contentHeight = o73Var.b.getContentHeight();
            h07 h07Var3 = o73Var.b.M0;
            if (h07Var3 != null) {
                f2 = h07Var3.e;
                f = h07Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U12 = (cm.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U13 = (cm.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U14 = cm.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U12) * U14, (-U13) * U14, U12 * U14, U13 * U14);
        }
        currentWidth = o73Var.getCurrentWidth();
        s73 s73Var = o73Var.H;
        currentHeight = o73Var.getCurrentHeight();
        int i = s73Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = nk4.z(s73Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(s73Var.d * 1.0f, s73Var.e * 1.0f);
        float f9 = (s73Var.f / z2) * containerWidth;
        ep8 ep8Var = o73Var.b;
        float U15 = (ep8Var == null || (h07Var = ep8Var.M0) == null) ? cm.U1(1.0f, f9, f5) : cm.U1(h07Var.c, f9, f5);
        canvas.scale(U15, U15);
        canvas.translate(s73Var.b * f7 * 1.0f, s73Var.c * f8 * 1.0f);
        float e = o73Var.d.e(false, i) + o73Var.b.getOrientation() + s73Var.g;
        h07 h07Var4 = o73Var.b.M0;
        canvas.rotate(h07Var4 == null ? cm.U1(0.0f, e, o73Var.s) : cm.U1(h07Var4.d + h07Var4.k, e, o73Var.s));
        canvas.rotate(o73Var.b.getOrientation());
        hn hnVar = o73Var.c;
        if (o73Var.I) {
            h07 h07Var5 = o73Var.b.M0;
            if (h07Var5 != null && h07Var5.l) {
                z = true;
            }
            z = false;
        } else {
            x73 x73Var = g73Var.P;
            if (x73Var != null) {
                z = x73Var.j;
            }
            z = false;
        }
        canvas.scale(cm.U1(1.0f, -1.0f, hnVar.d(z)), 1.0f);
        canvas.translate((-o73Var.b.getContentWidth()) / 2.0f, (-o73Var.b.getContentHeight()) / 2.0f);
        ep8 ep8Var2 = o73Var.b;
        Paint paint2 = ep8Var2.K0;
        Bitmap bitmap = ep8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(v18.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}

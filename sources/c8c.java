// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c8c extends FrameLayout {
    public LinearGradient a;
    public int b;
    public final Paint c;
    public final Paint d;
    public final xpa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f9c h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8c(f9c f9cVar, Context context, boolean z) {
        super(context);
        this.h = f9cVar;
        this.f = z;
        Paint paint = new Paint(3);
        this.c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint(3);
        this.d = paint2;
        ColorMatrix colorMatrix = new ColorMatrix();
        cm.i(colorMatrix, 0.4f);
        cm.o2(colorMatrix, 0.65f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.e = new xpa(f9cVar.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.f) {
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
            f9c f9cVar = this.h;
            v8c v8cVar = f9cVar.C0;
            xpa xpaVar = this.e;
            j6c.G1(this, v8cVar, xpaVar);
            v8c v8cVar2 = f9cVar.C0;
            float f = 1.0f;
            if (v8cVar2 != null && (v8cVar2.getBackground() instanceof rt7) && f9cVar.q1 < 0.0f) {
                f = 0.33f;
            }
            Paint paint = this.d;
            xpaVar.a(paint, f);
            canvas2.drawRect(rectF, paint);
            if (f9cVar.R1) {
                float f2 = f9cVar.s1;
                if (f2 > 0.0f) {
                    canvas2.drawColor(lq2.o(-16777216, (int) (f2 * 255.0f * f9cVar.t1)));
                }
            }
            canvas2.save();
            LinearGradient linearGradient = this.a;
            Paint paint2 = this.c;
            if (linearGradient == null || this.b != getHeight()) {
                int height = getHeight();
                this.b = height;
                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.a = linearGradient2;
                paint2.setShader(linearGradient2);
            }
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getMeasuredWidth() > cm.M(420.0f)) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(cm.M(420.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), TLObject.FLAG_30));
            }
        }
    }
}

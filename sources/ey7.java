// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ey7 extends FrameLayout {
    public final go a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ gy7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey7(gy7 gy7Var, Context context) {
        super(context);
        this.e = gy7Var;
        this.a = new go(250L, this, c93.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(fqd.u0(fqd.b5, gy7Var.K0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gy7 gy7Var = this.e;
        Integer num = gy7Var.o1;
        int intValue = num != null ? num.intValue() : fqd.u0(fqd.b5, gy7Var.K0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = gy7Var.k1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof fy7) {
                    fy7 fy7Var = (fy7) view;
                    f = Math.max(0.0f, fy7Var.getHeight() - fy7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float f3 = this.a.f(false, this.d <= ((float) an.m) ? 1.0f : 0.0f);
        float max = Math.max(an.m, this.d) - (an.m * f3);
        this.d = max;
        RectF rectF = an.P;
        rectF.set(gy7Var.v0, max, getWidth() - gy7Var.v0, an.M(8.0f) + getHeight());
        float Y1 = an.Y1(f3, an.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (gy7Var.H != null) {
            gy7Var.H.setTranslationY(Math.max((gy7Var.b.getY() + this.d) + gy7Var.u0, gy7Var.H.getHeight() + (an.M(56.0f) + an.m)) - gy7Var.H.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.d) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gy7 gy7Var = this.e;
        FrameLayout frameLayout = gy7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = gy7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        gy7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

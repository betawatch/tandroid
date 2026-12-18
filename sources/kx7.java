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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class kx7 extends FrameLayout {
    public final hn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ mx7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx7(mx7 mx7Var, Context context) {
        super(context);
        this.e = mx7Var;
        this.a = new hn(250L, this, i83.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(j6c.u0(j6c.b5, mx7Var.K0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        mx7 mx7Var = this.e;
        Integer num = mx7Var.o1;
        int intValue = num != null ? num.intValue() : j6c.u0(j6c.b5, mx7Var.K0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = mx7Var.k1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof lx7) {
                    lx7 lx7Var = (lx7) view;
                    f = Math.max(0.0f, lx7Var.getHeight() - lx7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) cm.m) ? 1.0f : 0.0f);
        float max = Math.max(cm.m, this.d) - (cm.m * e);
        this.d = max;
        RectF rectF = cm.P;
        rectF.set(mx7Var.v0, max, getWidth() - mx7Var.v0, cm.M(8.0f) + getHeight());
        float X1 = cm.X1(e, cm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (mx7Var.H != null) {
            mx7Var.H.setTranslationY(Math.max((mx7Var.b.getY() + this.d) + mx7Var.u0, mx7Var.H.getHeight() + (cm.M(56.0f) + cm.m)) - mx7Var.H.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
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
        mx7 mx7Var = this.e;
        FrameLayout frameLayout = mx7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = mx7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        mx7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

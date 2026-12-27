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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class sy7 extends FrameLayout {
    public final go a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ uy7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy7(uy7 uy7Var, Context context) {
        super(context);
        this.e = uy7Var;
        this.a = new go(250L, this, d93.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(ord.u0(ord.b5, uy7Var.K0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        uy7 uy7Var = this.e;
        Integer num = uy7Var.o1;
        int intValue = num != null ? num.intValue() : ord.u0(ord.b5, uy7Var.K0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = uy7Var.k1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof ty7) {
                    ty7 ty7Var = (ty7) view;
                    f = Math.max(0.0f, ty7Var.getHeight() - ty7Var.a.getMeasuredHeight());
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
        rectF.set(uy7Var.v0, max, getWidth() - uy7Var.v0, an.M(8.0f) + getHeight());
        float Y1 = an.Y1(f3, an.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (uy7Var.H != null) {
            uy7Var.H.setTranslationY(Math.max((uy7Var.b.getY() + this.d) + uy7Var.u0, uy7Var.H.getHeight() + (an.M(56.0f) + an.m)) - uy7Var.H.getBottom());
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
        uy7 uy7Var = this.e;
        FrameLayout frameLayout = uy7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = uy7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        uy7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

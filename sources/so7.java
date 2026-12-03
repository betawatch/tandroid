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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class so7 extends FrameLayout {
    public final tm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ uo7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so7(uo7 uo7Var, Context context) {
        super(context);
        this.e = uo7Var;
        this.a = new tm(250L, this, j63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(wtb.v0(wtb.h5, uo7Var.H0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        uo7 uo7Var = this.e;
        Integer num = uo7Var.l1;
        int intValue = num != null ? num.intValue() : wtb.v0(wtb.h5, uo7Var.H0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = uo7Var.h1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof to7) {
                    to7 to7Var = (to7) view;
                    f = Math.max(0.0f, to7Var.getHeight() - to7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) ol.m) ? 1.0f : 0.0f);
        float max = Math.max(ol.m, this.d) - (ol.m * e);
        this.d = max;
        RectF rectF = ol.P;
        rectF.set(uo7Var.s0, max, getWidth() - uo7Var.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (uo7Var.E != null) {
            uo7Var.E.setTranslationY(Math.max((uo7Var.b.getY() + this.d) + uo7Var.r0, uo7Var.E.getHeight() + (ol.M(56.0f) + ol.m)) - uo7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
        uo7 uo7Var = this.e;
        FrameLayout frameLayout = uo7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = uo7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        uo7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

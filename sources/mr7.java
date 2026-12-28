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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mr7 extends FrameLayout {
    public final sn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ or7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr7(or7 or7Var, Context context) {
        super(context);
        this.e = or7Var;
        this.a = new sn(250L, this, h63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(aje.u0(aje.b5, or7Var.K0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        or7 or7Var = this.e;
        Integer num = or7Var.o1;
        int intValue = num != null ? num.intValue() : aje.u0(aje.b5, or7Var.K0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = or7Var.k1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof nr7) {
                    nr7 nr7Var = (nr7) view;
                    f = Math.max(0.0f, nr7Var.getHeight() - nr7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float f3 = this.a.f(false, this.d <= ((float) nm.m) ? 1.0f : 0.0f);
        float max = Math.max(nm.m, this.d) - (nm.m * f3);
        this.d = max;
        RectF rectF = nm.P;
        rectF.set(or7Var.v0, max, getWidth() - or7Var.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f3, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (or7Var.H != null) {
            or7Var.H.setTranslationY(Math.max((or7Var.b.getY() + this.d) + or7Var.u0, or7Var.H.getHeight() + (nm.M(56.0f) + nm.m)) - or7Var.H.getBottom());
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
        or7 or7Var = this.e;
        FrameLayout frameLayout = or7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = or7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        or7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

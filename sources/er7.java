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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class er7 extends FrameLayout {
    public final gn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ gr7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er7(gr7 gr7Var, Context context) {
        super(context);
        this.e = gr7Var;
        this.a = new gn(250L, this, f73.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(cyb.u0(cyb.b5, gr7Var.H0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gr7 gr7Var = this.e;
        Integer num = gr7Var.l1;
        int intValue = num != null ? num.intValue() : cyb.u0(cyb.b5, gr7Var.H0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = gr7Var.h1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof fr7) {
                    fr7 fr7Var = (fr7) view;
                    f = Math.max(0.0f, fr7Var.getHeight() - fr7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) bm.m) ? 1.0f : 0.0f);
        float max = Math.max(bm.m, this.d) - (bm.m * e);
        this.d = max;
        RectF rectF = bm.P;
        rectF.set(gr7Var.s0, max, getWidth() - gr7Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (gr7Var.E != null) {
            gr7Var.E.setTranslationY(Math.max((gr7Var.b.getY() + this.d) + gr7Var.r0, gr7Var.E.getHeight() + (bm.M(56.0f) + bm.m)) - gr7Var.E.getBottom());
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
        gr7 gr7Var = this.e;
        FrameLayout frameLayout = gr7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = gr7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        gr7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

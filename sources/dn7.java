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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class dn7 extends FrameLayout {
    public final mm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ fn7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn7(fn7 fn7Var, Context context) {
        super(context);
        this.e = fn7Var;
        this.a = new mm(250L, this, v43.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(xrb.v0(xrb.h5, fn7Var.J0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        fn7 fn7Var = this.e;
        Integer num = fn7Var.p1;
        int intValue = num != null ? num.intValue() : xrb.v0(xrb.h5, fn7Var.J0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = fn7Var.l1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof en7) {
                    en7 en7Var = (en7) view;
                    f = Math.max(0.0f, en7Var.getHeight() - en7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) hl.m) ? 1.0f : 0.0f);
        float max = Math.max(hl.m, this.d) - (hl.m * e);
        this.d = max;
        RectF rectF = hl.P;
        rectF.set(fn7Var.u0, max, getWidth() - fn7Var.u0, hl.M(8.0f) + getHeight());
        float V1 = hl.V1(e, hl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (fn7Var.F != null) {
            fn7Var.F.setTranslationY(Math.max((fn7Var.b.getY() + this.d) + fn7Var.t0, fn7Var.F.getHeight() + (hl.M(56.0f) + hl.m)) - fn7Var.F.getBottom());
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
        fn7 fn7Var = this.e;
        FrameLayout frameLayout = fn7Var.o1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = fn7Var.o1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        fn7Var.l1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

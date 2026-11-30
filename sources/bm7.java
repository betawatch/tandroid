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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class bm7 extends FrameLayout {
    public final lm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ dm7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm7(dm7 dm7Var, Context context) {
        super(context);
        this.e = dm7Var;
        this.a = new lm(250L, this, t43.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(pqb.v0(pqb.h5, dm7Var.J0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        dm7 dm7Var = this.e;
        Integer num = dm7Var.p1;
        int intValue = num != null ? num.intValue() : pqb.v0(pqb.h5, dm7Var.J0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = dm7Var.l1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof cm7) {
                    cm7 cm7Var = (cm7) view;
                    f = Math.max(0.0f, cm7Var.getHeight() - cm7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) gl.m) ? 1.0f : 0.0f);
        float max = Math.max(gl.m, this.d) - (gl.m * e);
        this.d = max;
        RectF rectF = gl.P;
        rectF.set(dm7Var.u0, max, getWidth() - dm7Var.u0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (dm7Var.F != null) {
            dm7Var.F.setTranslationY(Math.max((dm7Var.b.getY() + this.d) + dm7Var.t0, dm7Var.F.getHeight() + (gl.M(56.0f) + gl.m)) - dm7Var.F.getBottom());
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
        dm7 dm7Var = this.e;
        FrameLayout frameLayout = dm7Var.o1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = dm7Var.o1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        dm7Var.l1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

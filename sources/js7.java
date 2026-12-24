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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class js7 extends FrameLayout {
    public final gn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ ls7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js7(ls7 ls7Var, Context context) {
        super(context);
        this.e = ls7Var;
        this.a = new gn(250L, this, a73.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(p0c.u0(p0c.b5, ls7Var.H0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ls7 ls7Var = this.e;
        Integer num = ls7Var.l1;
        int intValue = num != null ? num.intValue() : p0c.u0(p0c.b5, ls7Var.H0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = ls7Var.h1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof ks7) {
                    ks7 ks7Var = (ks7) view;
                    f = Math.max(0.0f, ks7Var.getHeight() - ks7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float f3 = this.a.f(false, this.d <= ((float) bm.m) ? 1.0f : 0.0f);
        float max = Math.max(bm.m, this.d) - (bm.m * f3);
        this.d = max;
        RectF rectF = bm.P;
        rectF.set(ls7Var.s0, max, getWidth() - ls7Var.s0, bm.M(8.0f) + getHeight());
        float Y1 = bm.Y1(f3, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (ls7Var.E != null) {
            ls7Var.E.setTranslationY(Math.max((ls7Var.b.getY() + this.d) + ls7Var.r0, ls7Var.E.getHeight() + (bm.M(56.0f) + bm.m)) - ls7Var.E.getBottom());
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
        ls7 ls7Var = this.e;
        FrameLayout frameLayout = ls7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = ls7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        ls7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}

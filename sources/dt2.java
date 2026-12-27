// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dt2 extends FrameLayout {
    public final go a;
    public float b;
    private final Path c;
    public final /* synthetic */ ht2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt2(ht2 ht2Var, Context context) {
        super(context);
        this.d = ht2Var;
        this.a = new go(250L, this, c93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ht2 ht2Var = this.d;
        View[] viewPages = ht2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                ft2 ft2Var = (ft2) view;
                this.b = (ft2Var.b() * Utilities.i(1.0f - Math.abs(ft2Var.getTranslationX() / ft2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (ft2Var.getVisibility() == 0) {
                    ft2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) an.m) ? 1.0f : 0.0f);
        float max = (Math.max(an.m, this.b) - (an.m * f)) - (an.M(10.0f) * Math.max(ht2Var.k1.e, ht2Var.l1.e));
        this.b = max;
        RectF rectF = an.P;
        rectF.set(ht2Var.v0, max, getWidth() - ht2Var.v0, an.M(8.0f) + getHeight());
        float Y1 = an.Y1(f, an.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, ht2Var.I1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.d.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}

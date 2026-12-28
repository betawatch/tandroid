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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class pq2 extends FrameLayout {
    public final sn a;
    public float b;
    private final Path c;
    public final /* synthetic */ tq2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq2(tq2 tq2Var, Context context) {
        super(context);
        this.d = tq2Var;
        this.a = new sn(250L, this, h63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tq2 tq2Var = this.d;
        View[] viewPages = tq2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                rq2 rq2Var = (rq2) view;
                this.b = (rq2Var.b() * Utilities.i(1.0f - Math.abs(rq2Var.getTranslationX() / rq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (rq2Var.getVisibility() == 0) {
                    rq2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) nm.m) ? 1.0f : 0.0f);
        float max = (Math.max(nm.m, this.b) - (nm.m * f)) - (nm.M(10.0f) * Math.max(tq2Var.k1.e, tq2Var.l1.e));
        this.b = max;
        RectF rectF = nm.P;
        rectF.set(tq2Var.v0, max, getWidth() - tq2Var.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, tq2Var.I1);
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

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sq2 extends FrameLayout {
    public final fn a;
    public float b;
    private final Path c;
    public final /* synthetic */ wq2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq2(wq2 wq2Var, Context context) {
        super(context);
        this.d = wq2Var;
        this.a = new fn(250L, this, r63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wq2 wq2Var = this.d;
        View[] viewPages = wq2Var.j1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                uq2 uq2Var = (uq2) view;
                this.b = (uq2Var.b() * Utilities.i(1.0f - Math.abs(uq2Var.getTranslationX() / uq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (uq2Var.getVisibility() == 0) {
                    uq2Var.c();
                }
            }
        }
        float e = this.a.e(false, this.b <= ((float) am.m) ? 1.0f : 0.0f);
        float max = (Math.max(am.m, this.b) - (am.m * e)) - (am.M(10.0f) * Math.max(wq2Var.h1.e, wq2Var.i1.e));
        this.b = max;
        RectF rectF = am.P;
        rectF.set(wq2Var.s0, max, getWidth() - wq2Var.s0, am.M(8.0f) + getHeight());
        float X1 = am.X1(e, am.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, wq2Var.F1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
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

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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mt2 extends FrameLayout {
    public final io a;
    public float b;
    private final Path c;
    public final /* synthetic */ qt2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt2(qt2 qt2Var, Context context) {
        super(context);
        this.d = qt2Var;
        this.a = new io(250L, this, m93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qt2 qt2Var = this.d;
        View[] viewPages = qt2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                ot2 ot2Var = (ot2) view;
                this.b = (ot2Var.b() * Utilities.i(1.0f - Math.abs(ot2Var.getTranslationX() / ot2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (ot2Var.getVisibility() == 0) {
                    ot2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) cn.m) ? 1.0f : 0.0f);
        float max = (Math.max(cn.m, this.b) - (cn.m * f)) - (cn.M(10.0f) * Math.max(qt2Var.k1.e, qt2Var.l1.e));
        this.b = max;
        RectF rectF = cn.P;
        rectF.set(qt2Var.v0, max, getWidth() - qt2Var.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, qt2Var.I1);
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

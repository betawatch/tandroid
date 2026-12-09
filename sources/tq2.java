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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tq2 extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final /* synthetic */ xq2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq2(xq2 xq2Var, Context context) {
        super(context);
        this.d = xq2Var;
        this.a = new gn(250L, this, t63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xq2 xq2Var = this.d;
        View[] viewPages = xq2Var.j1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                vq2 vq2Var = (vq2) view;
                this.b = (vq2Var.b() * Utilities.i(1.0f - Math.abs(vq2Var.getTranslationX() / vq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (vq2Var.getVisibility() == 0) {
                    vq2Var.c();
                }
            }
        }
        float e = this.a.e(false, this.b <= ((float) bm.m) ? 1.0f : 0.0f);
        float max = (Math.max(bm.m, this.b) - (bm.m * e)) - (bm.M(10.0f) * Math.max(xq2Var.h1.e, xq2Var.i1.e));
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(xq2Var.s0, max, getWidth() - xq2Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, xq2Var.F1);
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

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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qq2 extends FrameLayout {
    public final sn a;
    public float b;
    private final Path c;
    public final /* synthetic */ uq2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq2(uq2 uq2Var, Context context) {
        super(context);
        this.d = uq2Var;
        this.a = new sn(250L, this, i63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uq2 uq2Var = this.d;
        View[] viewPages = uq2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                sq2 sq2Var = (sq2) view;
                this.b = (sq2Var.b() * Utilities.i(1.0f - Math.abs(sq2Var.getTranslationX() / sq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (sq2Var.getVisibility() == 0) {
                    sq2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) nm.m) ? 1.0f : 0.0f);
        float max = (Math.max(nm.m, this.b) - (nm.m * f)) - (nm.M(10.0f) * Math.max(uq2Var.k1.e, uq2Var.l1.e));
        this.b = max;
        RectF rectF = nm.P;
        rectF.set(uq2Var.v0, max, getWidth() - uq2Var.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, uq2Var.I1);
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

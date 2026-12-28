// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p42 extends kf9 {
    public final /* synthetic */ byte i3;
    public final Paint j3;
    public final /* synthetic */ b52 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(b52 b52Var, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = b52Var;
                super(context, wieVar);
                this.j3 = new Paint();
                break;
            default:
                this.k3 = b52Var;
                this.j3 = new Paint();
                break;
        }
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        b52 b52Var = this.k3;
        switch (b) {
            case 0:
                if (b52Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(aje.v0(null, aje.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (b52Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(aje.v0(null, aje.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (this.k3.M == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v42 extends eg9 {
    public final /* synthetic */ byte g3;
    public final Paint h3;
    public final /* synthetic */ h52 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v42(h52 h52Var, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.g3 = b;
        switch (b) {
            case 1:
                this.i3 = h52Var;
                super(context, aybVar);
                this.h3 = new Paint();
                break;
            default:
                this.i3 = h52Var;
                this.h3 = new Paint();
                break;
        }
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        Paint paint = this.h3;
        float f = 2.1474836E9f;
        h52 h52Var = this.i3;
        switch (b) {
            case 0:
                if (h52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(eyb.v0(null, eyb.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (h52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(eyb.v0(null, eyb.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (this.i3.J == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

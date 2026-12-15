// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mc8 extends d1c {
    public final /* synthetic */ byte K = 1;

    public /* synthetic */ mc8(Context context, gr5 gr5Var, int i) {
        super(context, gr5Var, i);
    }

    public final /* synthetic */ void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.K) {
            case 0:
                if (!canvas.isHardwareAccelerated()) {
                    jsc.a(canvas, this, new mb7(this, (byte) 12));
                    break;
                } else {
                    super.draw(canvas);
                    break;
                }
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // d1c, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.K) {
            case 1:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public /* synthetic */ mc8(Context context, gr5 gr5Var, int i, long j, ayb aybVar) {
        super(context, gr5Var, i, j, aybVar);
    }
}

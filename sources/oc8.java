// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oc8 extends f1c {
    public final /* synthetic */ byte K = 1;

    public /* synthetic */ oc8(Context context, ir5 ir5Var, int i) {
        super(context, ir5Var, i);
    }

    public final /* synthetic */ void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.K) {
            case 0:
                if (!canvas.isHardwareAccelerated()) {
                    lsc.a(canvas, this, new ob7(this, (byte) 12));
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

    @Override // f1c, android.view.ViewGroup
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

    public /* synthetic */ oc8(Context context, ir5 ir5Var, int i, long j, cyb cybVar) {
        super(context, ir5Var, i, j, cybVar);
    }
}

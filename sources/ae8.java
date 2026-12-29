// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ae8 extends toe {
    public final /* synthetic */ byte N = 1;

    public /* synthetic */ ae8(Context context, lr5 lr5Var, int i) {
        super(context, lr5Var, i);
    }

    public final /* synthetic */ void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.N) {
            case 0:
                if (!canvas.isHardwareAccelerated()) {
                    uif.a(canvas, this, new mc7(this, (byte) 12));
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

    @Override // toe, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.N) {
            case 1:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public /* synthetic */ ae8(Context context, lr5 lr5Var, int i, long j, ule uleVar) {
        super(context, lr5Var, i, j, uleVar);
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ce8 extends p3c {
    public final /* synthetic */ byte K = 1;

    public /* synthetic */ ce8(Context context, tr5 tr5Var, int i) {
        super(context, tr5Var, i);
    }

    public final /* synthetic */ void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.K) {
            case 0:
                if (!canvas.isHardwareAccelerated()) {
                    svc.a(canvas, this, new qc7(this, (byte) 12));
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

    @Override // p3c, android.view.ViewGroup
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

    public /* synthetic */ ce8(Context context, tr5 tr5Var, int i, long j, k0c k0cVar) {
        super(context, tr5Var, i, j, k0cVar);
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qj8 extends dac {
    public final /* synthetic */ byte N = 1;

    public /* synthetic */ qj8(Context context, dx5 dx5Var, int i) {
        super(context, dx5Var, i);
    }

    public final /* synthetic */ void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.N) {
            case 0:
                if (!canvas.isHardwareAccelerated()) {
                    s3d.a(canvas, this, new bi7(this, (byte) 12));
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

    @Override // dac, android.view.ViewGroup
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

    public /* synthetic */ qj8(Context context, dx5 dx5Var, int i, long j, z6c z6cVar) {
        super(context, dx5Var, i, j, z6cVar);
    }
}

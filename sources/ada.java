// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ada extends psc {
    public boolean x0;
    public final /* synthetic */ fda y0;
    public final /* synthetic */ fda z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ada(fda fdaVar, Context context) {
        super(context);
        this.z0 = fdaVar;
        this.y0 = fdaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.x0 = true;
        }
        if (this.x0 && this.y0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.x0 = true;
        }
        if (!this.x0 || this.y0.y > 0) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.z0.getCurrentTopOffset();
        if (y >= currentTopOffset || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // psc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        fda fdaVar = this.z0;
        currentTopOffset = fdaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = fdaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - fdaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // psc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        fda fdaVar = this.z0;
        currentTopOffset = fdaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = fdaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - fdaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

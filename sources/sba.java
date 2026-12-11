// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class sba extends mqc {
    public boolean x0;
    public final /* synthetic */ xba y0;
    public final /* synthetic */ xba z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sba(xba xbaVar, Context context) {
        super(context);
        this.z0 = xbaVar;
        this.y0 = xbaVar;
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

    @Override // mqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        xba xbaVar = this.z0;
        currentTopOffset = xbaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = xbaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - xbaVar.d) > am.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // mqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        xba xbaVar = this.z0;
        currentTopOffset = xbaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = xbaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - xbaVar.d) > am.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

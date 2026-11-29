// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class t6a extends hlc {
    public boolean x0;
    public final /* synthetic */ y6a y0;
    public final /* synthetic */ y6a z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6a(y6a y6aVar, Context context) {
        super(context);
        this.z0 = y6aVar;
        this.y0 = y6aVar;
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

    @Override // hlc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        y6a y6aVar = this.z0;
        currentTopOffset = y6aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = y6aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - y6aVar.d) > hm.L(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // hlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        y6a y6aVar = this.z0;
        currentTopOffset = y6aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = y6aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - y6aVar.d) > hm.L(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

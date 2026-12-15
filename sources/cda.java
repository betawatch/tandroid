// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class cda extends rsc {
    public boolean x0;
    public final /* synthetic */ hda y0;
    public final /* synthetic */ hda z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cda(hda hdaVar, Context context) {
        super(context);
        this.z0 = hdaVar;
        this.y0 = hdaVar;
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

    @Override // rsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        hda hdaVar = this.z0;
        currentTopOffset = hdaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = hdaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - hdaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // rsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        hda hdaVar = this.z0;
        currentTopOffset = hdaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = hdaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - hdaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

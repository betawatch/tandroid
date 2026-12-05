// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uaa extends vpc {
    public boolean x0;
    public final /* synthetic */ zaa y0;
    public final /* synthetic */ zaa z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uaa(zaa zaaVar, Context context) {
        super(context);
        this.z0 = zaaVar;
        this.y0 = zaaVar;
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

    @Override // vpc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        zaa zaaVar = this.z0;
        currentTopOffset = zaaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = zaaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - zaaVar.d) > pl.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // vpc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        zaa zaaVar = this.z0;
        currentTopOffset = zaaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = zaaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - zaaVar.d) > pl.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class t7a extends emc {
    public boolean x0;
    public final /* synthetic */ y7a y0;
    public final /* synthetic */ y7a z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7a(y7a y7aVar, Context context) {
        super(context);
        this.z0 = y7aVar;
        this.y0 = y7aVar;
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

    @Override // emc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        y7a y7aVar = this.z0;
        currentTopOffset = y7aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = y7aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - y7aVar.d) > hl.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // emc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        y7a y7aVar = this.z0;
        currentTopOffset = y7aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = y7aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - y7aVar.d) > hl.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

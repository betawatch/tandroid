// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gma extends poe {
    public boolean A0;
    public final /* synthetic */ lma B0;
    public final /* synthetic */ lma C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gma(lma lmaVar, Context context) {
        super(context);
        this.C0 = lmaVar;
        this.B0 = lmaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (this.A0 && this.B0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (!this.A0 || this.B0.y > 0) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.C0.getCurrentTopOffset();
        if (y >= currentTopOffset || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // poe, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        lma lmaVar = this.C0;
        currentTopOffset = lmaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = lmaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - lmaVar.d) > an.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // poe, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        lma lmaVar = this.C0;
        currentTopOffset = lmaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = lmaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - lmaVar.d) > an.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

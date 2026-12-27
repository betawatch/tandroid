// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gla extends ane {
    public boolean A0;
    public final /* synthetic */ lla B0;
    public final /* synthetic */ lla C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gla(lla llaVar, Context context) {
        super(context);
        this.C0 = llaVar;
        this.B0 = llaVar;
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

    @Override // ane, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        lla llaVar = this.C0;
        currentTopOffset = llaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = llaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - llaVar.d) > an.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // ane, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        lla llaVar = this.C0;
        currentTopOffset = llaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = llaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - llaVar.d) > an.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

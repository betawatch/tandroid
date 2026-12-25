// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ola extends y3d {
    public boolean A0;
    public final /* synthetic */ tla B0;
    public final /* synthetic */ tla C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ola(tla tlaVar, Context context) {
        super(context);
        this.C0 = tlaVar;
        this.B0 = tlaVar;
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

    @Override // y3d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        tla tlaVar = this.C0;
        currentTopOffset = tlaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = tlaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - tlaVar.d) > cn.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // y3d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        tla tlaVar = this.C0;
        currentTopOffset = tlaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = tlaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - tlaVar.d) > cn.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

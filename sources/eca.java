// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class eca extends dff {
    public boolean A0;
    public final /* synthetic */ jca B0;
    public final /* synthetic */ jca C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eca(jca jcaVar, Context context) {
        super(context);
        this.C0 = jcaVar;
        this.B0 = jcaVar;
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

    @Override // dff, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        jca jcaVar = this.C0;
        currentTopOffset = jcaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = jcaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - jcaVar.d) > nm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // dff, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        jca jcaVar = this.C0;
        currentTopOffset = jcaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = jcaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - jcaVar.d) > nm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

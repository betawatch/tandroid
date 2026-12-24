// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class oma extends j5d {
    public boolean A0;
    public final /* synthetic */ tma B0;
    public final /* synthetic */ tma C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oma(tma tmaVar, Context context) {
        super(context);
        this.C0 = tmaVar;
        this.B0 = tmaVar;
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

    @Override // j5d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        tma tmaVar = this.C0;
        currentTopOffset = tmaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = tmaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - tmaVar.d) > cn.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // j5d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        tma tmaVar = this.C0;
        currentTopOffset = tmaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = tmaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - tmaVar.d) > cn.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

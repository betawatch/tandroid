// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class m6a extends wkc {
    public boolean x0;
    public final /* synthetic */ r6a y0;
    public final /* synthetic */ r6a z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6a(r6a r6aVar, Context context) {
        super(context);
        this.z0 = r6aVar;
        this.y0 = r6aVar;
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

    @Override // wkc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        r6a r6aVar = this.z0;
        currentTopOffset = r6aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = r6aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - r6aVar.d) > gl.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // wkc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        r6a r6aVar = this.z0;
        currentTopOffset = r6aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = r6aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - r6aVar.d) > gl.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

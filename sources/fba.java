// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class fba extends cqc {
    public boolean x0;
    public final /* synthetic */ kba y0;
    public final /* synthetic */ kba z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fba(kba kbaVar, Context context) {
        super(context);
        this.z0 = kbaVar;
        this.y0 = kbaVar;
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

    @Override // cqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        kba kbaVar = this.z0;
        currentTopOffset = kbaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = kbaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - kbaVar.d) > ul.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // cqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        kba kbaVar = this.z0;
        currentTopOffset = kbaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = kbaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - kbaVar.d) > ul.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

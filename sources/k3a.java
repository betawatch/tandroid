// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class k3a extends drf {
    public boolean A0;
    public final /* synthetic */ p3a B0;
    public final /* synthetic */ p3a C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3a(p3a p3aVar, Context context) {
        super(context);
        this.C0 = p3aVar;
        this.B0 = p3aVar;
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

    @Override // drf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        p3a p3aVar = this.C0;
        currentTopOffset = p3aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = p3aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - p3aVar.d) > pm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // drf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        p3a p3aVar = this.C0;
        currentTopOffset = p3aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = p3aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - p3aVar.d) > pm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}

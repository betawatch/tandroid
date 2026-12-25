// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qpc extends un9 {
    public final /* synthetic */ xpc i3;
    public final /* synthetic */ aqc j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpc(aqc aqcVar, Context context, xpc xpcVar) {
        super(context, null);
        this.j3 = aqcVar;
        this.i3 = xpcVar;
    }

    @Override // un9
    public final boolean L0(float f) {
        return f >= ((float) (cn.M(58.0f) + this.j3.I));
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.j3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.i3.d(this, motionEvent);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.j3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.L) {
            return;
        }
        super.requestLayout();
    }
}

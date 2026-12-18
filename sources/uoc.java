// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uoc extends bn9 {
    public final /* synthetic */ bpc j3;
    public final /* synthetic */ epc k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uoc(epc epcVar, Context context, bpc bpcVar) {
        super(context, null);
        this.k3 = epcVar;
        this.j3 = bpcVar;
    }

    @Override // bn9
    public final boolean K0(float f) {
        return f >= ((float) (cm.M(58.0f) + this.k3.I));
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.k3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.j3.d(this, motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.k3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k3.L) {
            return;
        }
        super.requestLayout();
    }
}

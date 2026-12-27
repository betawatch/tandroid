// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dae extends oo9 {
    public final /* synthetic */ kae i3;
    public final /* synthetic */ nae j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dae(nae naeVar, Context context, kae kaeVar) {
        super(context, null);
        this.j3 = naeVar;
        this.i3 = kaeVar;
    }

    @Override // oo9
    public final boolean L0(float f) {
        return f >= ((float) (an.M(58.0f) + this.j3.I));
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.j3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.i3.d(this, motionEvent);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.j3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.L) {
            return;
        }
        super.requestLayout();
    }
}

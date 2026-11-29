// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t8c extends u99 {
    public final /* synthetic */ a9c f3;
    public final /* synthetic */ e9c g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8c(e9c e9cVar, Context context, a9c a9cVar) {
        super(context, null);
        this.g3 = e9cVar;
        this.f3 = a9cVar;
    }

    @Override // u99
    public final boolean G0(float f) {
        return f >= ((float) (hm.L(58.0f) + this.g3.F));
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.f3.d(this, motionEvent);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.I) {
            return;
        }
        super.requestLayout();
    }
}

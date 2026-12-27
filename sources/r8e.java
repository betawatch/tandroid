// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r8e extends pn9 {
    public final /* synthetic */ y8e i3;
    public final /* synthetic */ b9e j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8e(b9e b9eVar, Context context, y8e y8eVar) {
        super(context, null);
        this.j3 = b9eVar;
        this.i3 = y8eVar;
    }

    @Override // pn9
    public final boolean L0(float f) {
        return f >= ((float) (an.M(58.0f) + this.j3.I));
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.j3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.i3.d(this, motionEvent);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.j3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.L) {
            return;
        }
        super.requestLayout();
    }
}

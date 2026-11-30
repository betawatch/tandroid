// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j8c extends l99 {
    public final /* synthetic */ q8c f3;
    public final /* synthetic */ t8c g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8c(t8c t8cVar, Context context, q8c q8cVar) {
        super(context, null);
        this.g3 = t8cVar;
        this.f3 = q8cVar;
    }

    @Override // l99
    public final boolean H0(float f) {
        return f >= ((float) (gl.M(58.0f) + this.g3.F));
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.f3.d(this, motionEvent);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.I) {
            return;
        }
        super.requestLayout();
    }
}

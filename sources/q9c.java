// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q9c extends ra9 {
    public final /* synthetic */ x9c f3;
    public final /* synthetic */ aac g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9c(aac aacVar, Context context, x9c x9cVar) {
        super(context, null);
        this.g3 = aacVar;
        this.f3 = x9cVar;
    }

    @Override // ra9
    public final boolean H0(float f) {
        return f >= ((float) (hl.M(58.0f) + this.g3.F));
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.f3.d(this, motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.I) {
            return;
        }
        super.requestLayout();
    }
}

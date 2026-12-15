// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cgc extends eg9 {
    public final /* synthetic */ jgc g3;
    public final /* synthetic */ mgc h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgc(mgc mgcVar, Context context, jgc jgcVar) {
        super(context, null);
        this.h3 = mgcVar;
        this.g3 = jgcVar;
    }

    @Override // eg9
    public final boolean K0(float f) {
        return f >= ((float) (bm.M(58.0f) + this.h3.F));
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.h3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.g3.d(this, motionEvent);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3.I) {
            return;
        }
        super.requestLayout();
    }
}

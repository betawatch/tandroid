// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fec extends hf9 {
    public final /* synthetic */ mec g3;
    public final /* synthetic */ pec h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fec(pec pecVar, Context context, mec mecVar) {
        super(context, null);
        this.h3 = pecVar;
        this.g3 = mecVar;
    }

    @Override // hf9
    public final boolean J0(float f) {
        return f >= ((float) (bm.M(58.0f) + this.h3.F));
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.h3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.g3.d(this, motionEvent);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3.I) {
            return;
        }
        super.requestLayout();
    }
}

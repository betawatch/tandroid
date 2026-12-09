// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class knb extends hf9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ nnb i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public knb(nnb nnbVar, Context context) {
        super(context, null);
        this.i3 = nnbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        rcb rcbVar = this.i3.d;
        if (rcbVar != null) {
            rcbVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        wy2 previewDelegate;
        yy2 e = yy2.e();
        nnb nnbVar = this.i3;
        knb knbVar = nnbVar.e;
        previewDelegate = nnbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, knbVar, previewDelegate, this.o2);
    }
}

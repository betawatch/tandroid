// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uib extends ra9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ xib h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uib(xib xibVar, Context context) {
        super(context, null);
        this.h3 = xibVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        ecb ecbVar = this.h3.d;
        if (ecbVar != null) {
            ecbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ax2 previewDelegate;
        cx2 e = cx2.e();
        xib xibVar = this.h3;
        uib uibVar = xibVar.e;
        previewDelegate = xibVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, uibVar, previewDelegate, this.o2);
    }
}

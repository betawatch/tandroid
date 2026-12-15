// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rob extends ag9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ uob i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rob(uob uobVar, Context context) {
        super(context, null);
        this.i3 = uobVar;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        uob uobVar = this.i3;
        rob robVar = uobVar.e;
        previewDelegate = uobVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, robVar, previewDelegate, this.o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        bib bibVar = this.i3.d;
        if (bibVar != null) {
            bibVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}

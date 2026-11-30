// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nhb extends l99 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ qhb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nhb(qhb qhbVar, Context context) {
        super(context, null);
        this.h3 = qhbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        wab wabVar = this.h3.d;
        if (wabVar != null) {
            wabVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yw2 previewDelegate;
        ax2 e = ax2.e();
        qhb qhbVar = this.h3;
        nhb nhbVar = qhbVar.e;
        previewDelegate = qhbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, nhbVar, previewDelegate, this.o2);
    }
}

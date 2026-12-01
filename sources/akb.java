// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class akb extends ub9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ dkb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akb(dkb dkbVar, Context context) {
        super(context, null);
        this.h3 = dkbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        idb idbVar = this.h3.d;
        if (idbVar != null) {
            idbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        tx2 previewDelegate;
        vx2 e = vx2.e();
        dkb dkbVar = this.h3;
        akb akbVar = dkbVar.e;
        previewDelegate = dkbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, akbVar, previewDelegate, this.o2);
    }
}

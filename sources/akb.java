// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

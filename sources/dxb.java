// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dxb extends bn9 {
    public boolean j3;
    public boolean k3;
    public final /* synthetic */ gxb l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxb(gxb gxbVar, Context context) {
        super(context, null);
        this.l3 = gxbVar;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l03 previewDelegate;
        n03 e = n03.e();
        gxb gxbVar = this.l3;
        dxb dxbVar = gxbVar.e;
        previewDelegate = gxbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, dxbVar, previewDelegate, this.r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.j3 == canScrollHorizontally && this.k3 == canScrollHorizontally2) {
            return;
        }
        ylb ylbVar = this.l3.d;
        if (ylbVar != null) {
            ylbVar.invalidate();
        }
        this.j3 = canScrollHorizontally;
        this.k3 = canScrollHorizontally2;
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sxb extends pn9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ vxb k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sxb(vxb vxbVar, Context context) {
        super(context, null);
        this.k3 = vxbVar;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e13 previewDelegate;
        g13 e = g13.e();
        vxb vxbVar = this.k3;
        sxb sxbVar = vxbVar.e;
        previewDelegate = vxbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, sxbVar, previewDelegate, this.r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.i3 == canScrollHorizontally && this.j3 == canScrollHorizontally2) {
            return;
        }
        brb brbVar = this.k3.d;
        if (brbVar != null) {
            brbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}

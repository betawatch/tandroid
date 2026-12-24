// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fzb extends uo9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ izb k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzb(izb izbVar, Context context) {
        super(context, null);
        this.k3 = izbVar;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n13 previewDelegate;
        p13 e = p13.e();
        izb izbVar = this.k3;
        fzb fzbVar = izbVar.e;
        previewDelegate = izbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, fzbVar, previewDelegate, this.r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.i3 == canScrollHorizontally && this.j3 == canScrollHorizontally2) {
            return;
        }
        gsb gsbVar = this.k3.d;
        if (gsbVar != null) {
            gsbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}

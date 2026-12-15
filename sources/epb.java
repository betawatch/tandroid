// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class epb extends gg9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ hpb i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epb(hpb hpbVar, Context context) {
        super(context, null);
        this.i3 = hpbVar;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        hpb hpbVar = this.i3;
        epb epbVar = hpbVar.e;
        previewDelegate = hpbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, epbVar, previewDelegate, this.o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        nib nibVar = this.i3.d;
        if (nibVar != null) {
            nibVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}

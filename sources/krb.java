// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class krb extends bi9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ nrb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krb(nrb nrbVar, Context context) {
        super(context, null);
        this.h3 = nrbVar;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        dz2 previewDelegate;
        fz2 e = fz2.e();
        nrb nrbVar = this.h3;
        krb krbVar = nrbVar.e;
        previewDelegate = nrbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, krbVar, previewDelegate, this.o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        lnb lnbVar = this.h3.d;
        if (lnbVar != null) {
            lnbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }
}

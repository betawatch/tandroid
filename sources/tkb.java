// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tkb extends mc9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ wkb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkb(wkb wkbVar, Context context) {
        super(context, null);
        this.h3 = wkbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        beb bebVar = this.h3.d;
        if (bebVar != null) {
            bebVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ny2 previewDelegate;
        py2 e = py2.e();
        wkb wkbVar = this.h3;
        tkb tkbVar = wkbVar.e;
        previewDelegate = wkbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, tkbVar, previewDelegate, this.o2);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        my2 previewDelegate;
        oy2 e = oy2.e();
        wkb wkbVar = this.h3;
        tkb tkbVar = wkbVar.e;
        previewDelegate = wkbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, tkbVar, previewDelegate, this.o2);
    }
}

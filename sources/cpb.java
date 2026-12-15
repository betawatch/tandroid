// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cpb extends eg9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ fpb i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpb(fpb fpbVar, Context context) {
        super(context, null);
        this.i3 = fpbVar;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        fpb fpbVar = this.i3;
        cpb cpbVar = fpbVar.e;
        previewDelegate = fpbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, cpbVar, previewDelegate, this.o2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        lib libVar = this.i3.d;
        if (libVar != null) {
            libVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}

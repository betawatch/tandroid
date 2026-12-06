// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class omb extends ce9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ rmb i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omb(rmb rmbVar, Context context) {
        super(context, null);
        this.i3 = rmbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        zfb zfbVar = this.i3.d;
        if (zfbVar != null) {
            zfbVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ry2 previewDelegate;
        ty2 e = ty2.e();
        rmb rmbVar = this.i3;
        omb ombVar = rmbVar.e;
        previewDelegate = rmbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, ombVar, previewDelegate, this.o2);
    }
}

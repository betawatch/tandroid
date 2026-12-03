// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class skb extends lc9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ vkb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skb(vkb vkbVar, Context context) {
        super(context, null);
        this.h3 = vkbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        aeb aebVar = this.h3.d;
        if (aebVar != null) {
            aebVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        my2 previewDelegate;
        oy2 e = oy2.e();
        vkb vkbVar = this.h3;
        skb skbVar = vkbVar.e;
        previewDelegate = vkbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, skbVar, previewDelegate, this.o2);
    }
}

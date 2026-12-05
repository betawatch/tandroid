// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gmb extends td9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ jmb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmb(jmb jmbVar, Context context) {
        super(context, null);
        this.h3 = jmbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        qfb qfbVar = this.h3.d;
        if (qfbVar != null) {
            qfbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        my2 previewDelegate;
        oy2 e = oy2.e();
        jmb jmbVar = this.h3;
        gmb gmbVar = jmbVar.e;
        previewDelegate = jmbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, gmbVar, previewDelegate, this.o2);
    }
}

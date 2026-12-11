// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gnb extends ye9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ jnb i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gnb(jnb jnbVar, Context context) {
        super(context, null);
        this.i3 = jnbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        pgb pgbVar = this.i3.d;
        if (pgbVar != null) {
            pgbVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ty2 previewDelegate;
        vy2 e = vy2.e();
        jnb jnbVar = this.i3;
        gnb gnbVar = jnbVar.e;
        previewDelegate = jnbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, gnbVar, previewDelegate, this.o2);
    }
}

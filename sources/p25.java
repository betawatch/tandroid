// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p25 extends bl9 {
    public final /* synthetic */ ViewTreeObserver P;
    public final /* synthetic */ h25 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p25(long j, String str, long j2, ewb ewbVar, ViewTreeObserver viewTreeObserver, h25 h25Var) {
        super(j, str, j2, ewbVar);
        this.P = viewTreeObserver;
        this.Q = h25Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.P.removeOnPreDrawListener(this.Q);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.P.addOnPreDrawListener(this.Q);
    }
}

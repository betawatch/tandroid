// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c35 extends em9 {
    public final /* synthetic */ ViewTreeObserver R;
    public final /* synthetic */ u25 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c35(long j, String str, long j2, rxb rxbVar, ViewTreeObserver viewTreeObserver, u25 u25Var) {
        super(j, str, j2, rxbVar);
        this.R = viewTreeObserver;
        this.S = u25Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.R.removeOnPreDrawListener(this.S);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.R.addOnPreDrawListener(this.S);
    }
}

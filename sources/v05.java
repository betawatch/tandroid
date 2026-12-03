// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v05 extends xi9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ n05 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v05(long j, String str, long j2, rtb rtbVar, ViewTreeObserver viewTreeObserver, n05 n05Var) {
        super(j, str, j2, rtbVar);
        this.d0 = viewTreeObserver;
        this.e0 = n05Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.d0.removeOnPreDrawListener(this.e0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.d0.addOnPreDrawListener(this.e0);
    }
}

// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h35 extends km9 {
    public final /* synthetic */ ViewTreeObserver R;
    public final /* synthetic */ z25 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h35(long j, String str, long j2, cyb cybVar, ViewTreeObserver viewTreeObserver, z25 z25Var) {
        super(j, str, j2, cybVar);
        this.R = viewTreeObserver;
        this.S = z25Var;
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

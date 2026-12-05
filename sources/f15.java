// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f15 extends ek9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ x05 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f15(long j, String str, long j2, hvb hvbVar, ViewTreeObserver viewTreeObserver, x05 x05Var) {
        super(j, str, j2, hvbVar);
        this.d0 = viewTreeObserver;
        this.e0 = x05Var;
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

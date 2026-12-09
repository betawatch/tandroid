// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p25 extends jl9 {
    public final /* synthetic */ ViewTreeObserver S;
    public final /* synthetic */ h25 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p25(long j, String str, long j2, iwb iwbVar, ViewTreeObserver viewTreeObserver, h25 h25Var) {
        super(j, str, j2, iwbVar);
        this.S = viewTreeObserver;
        this.T = h25Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.S.removeOnPreDrawListener(this.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.S.addOnPreDrawListener(this.T);
    }
}

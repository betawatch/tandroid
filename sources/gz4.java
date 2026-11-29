// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gz4 extends hg9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ yy4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz4(long j, String str, long j2, wqb wqbVar, ViewTreeObserver viewTreeObserver, yy4 yy4Var) {
        super(j, str, j2, wqbVar);
        this.d0 = viewTreeObserver;
        this.e0 = yy4Var;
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

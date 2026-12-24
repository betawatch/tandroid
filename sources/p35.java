// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class p35 extends ho9 {
    public final /* synthetic */ ViewTreeObserver S;
    public final /* synthetic */ h35 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p35(long j, String str, long j2, k0c k0cVar, ViewTreeObserver viewTreeObserver, h35 h35Var) {
        super(j, str, j2, k0cVar);
        this.S = viewTreeObserver;
        this.T = h35Var;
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

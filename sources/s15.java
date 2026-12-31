// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s15 extends uh9 {
    public final /* synthetic */ ViewTreeObserver U;
    public final /* synthetic */ l15 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s15(long j, String str, long j2, wue wueVar, ViewTreeObserver viewTreeObserver, l15 l15Var) {
        super(j, str, j2, wueVar);
        this.U = viewTreeObserver;
        this.V = l15Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.U.removeOnPreDrawListener(this.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.U.addOnPreDrawListener(this.V);
    }
}

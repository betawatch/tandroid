// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p85 extends zt9 {
    public final /* synthetic */ ViewTreeObserver W;
    public final /* synthetic */ h85 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p85(long j, String str, long j2, z6c z6cVar, ViewTreeObserver viewTreeObserver, h85 h85Var) {
        super(j, str, j2, z6cVar);
        this.W = viewTreeObserver;
        this.X = h85Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.W.removeOnPreDrawListener(this.X);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.W.addOnPreDrawListener(this.X);
    }
}

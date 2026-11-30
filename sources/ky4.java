// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ky4 extends xf9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ cy4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky4(long j, String str, long j2, kqb kqbVar, ViewTreeObserver viewTreeObserver, cy4 cy4Var) {
        super(j, str, j2, kqbVar);
        this.d0 = viewTreeObserver;
        this.e0 = cy4Var;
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

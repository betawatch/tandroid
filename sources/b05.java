// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b05 extends ii9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ tz4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b05(long j, String str, long j2, atb atbVar, ViewTreeObserver viewTreeObserver, tz4 tz4Var) {
        super(j, str, j2, atbVar);
        this.d0 = viewTreeObserver;
        this.e0 = tz4Var;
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

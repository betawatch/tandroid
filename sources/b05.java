// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c05 extends ii9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ uz4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c05(long j, String str, long j2, ysb ysbVar, ViewTreeObserver viewTreeObserver, uz4 uz4Var) {
        super(j, str, j2, ysbVar);
        this.d0 = viewTreeObserver;
        this.e0 = uz4Var;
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

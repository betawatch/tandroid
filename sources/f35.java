// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f35 extends im9 {
    public final /* synthetic */ ViewTreeObserver R;
    public final /* synthetic */ x25 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f35(long j, String str, long j2, ayb aybVar, ViewTreeObserver viewTreeObserver, x25 x25Var) {
        super(j, str, j2, aybVar);
        this.R = viewTreeObserver;
        this.S = x25Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.R.removeOnPreDrawListener(this.S);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.R.addOnPreDrawListener(this.S);
    }
}

// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e35 extends hm9 {
    public final /* synthetic */ ViewTreeObserver R;
    public final /* synthetic */ w25 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e35(long j, String str, long j2, yxb yxbVar, ViewTreeObserver viewTreeObserver, w25 w25Var) {
        super(j, str, j2, yxbVar);
        this.R = viewTreeObserver;
        this.S = w25Var;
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

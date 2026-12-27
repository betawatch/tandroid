// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l85 extends vt9 {
    public final /* synthetic */ ViewTreeObserver W;
    public final /* synthetic */ d85 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(long j, String str, long j2, bqd bqdVar, ViewTreeObserver viewTreeObserver, d85 d85Var) {
        super(j, str, j2, bqdVar);
        this.W = viewTreeObserver;
        this.X = d85Var;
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

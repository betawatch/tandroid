// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m85 extends uu9 {
    public final /* synthetic */ ViewTreeObserver W;
    public final /* synthetic */ e85 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m85(long j, String str, long j2, krd krdVar, ViewTreeObserver viewTreeObserver, e85 e85Var) {
        super(j, str, j2, krdVar);
        this.W = viewTreeObserver;
        this.X = e85Var;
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

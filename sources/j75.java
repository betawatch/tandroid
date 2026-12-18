// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j75 extends it9 {
    public final /* synthetic */ ViewTreeObserver V;
    public final /* synthetic */ b75 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j75(long j, String str, long j2, f6c f6cVar, ViewTreeObserver viewTreeObserver, b75 b75Var) {
        super(j, str, j2, f6cVar);
        this.V = viewTreeObserver;
        this.W = b75Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.V.removeOnPreDrawListener(this.W);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.V.addOnPreDrawListener(this.W);
    }
}

// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l45 extends hn9 {
    public final /* synthetic */ ViewTreeObserver U;
    public final /* synthetic */ d45 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(long j, String str, long j2, ule uleVar, ViewTreeObserver viewTreeObserver, d45 d45Var) {
        super(j, str, j2, uleVar);
        this.U = viewTreeObserver;
        this.V = d45Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.U.removeOnPreDrawListener(this.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.U.addOnPreDrawListener(this.V);
    }
}

// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fz4 extends eh9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ xy4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz4(long j, String str, long j2, trb trbVar, ViewTreeObserver viewTreeObserver, xy4 xy4Var) {
        super(j, str, j2, trbVar);
        this.d0 = viewTreeObserver;
        this.e0 = xy4Var;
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

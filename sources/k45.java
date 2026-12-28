// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k45 extends ol9 {
    public final /* synthetic */ ViewTreeObserver W;
    public final /* synthetic */ c45 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k45(long j, String str, long j2, wie wieVar, ViewTreeObserver viewTreeObserver, c45 c45Var) {
        super(j, str, j2, wieVar);
        this.W = viewTreeObserver;
        this.X = c45Var;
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

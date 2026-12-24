// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r85 extends zu9 {
    public final /* synthetic */ ViewTreeObserver V;
    public final /* synthetic */ j85 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r85(long j, String str, long j2, h8c h8cVar, ViewTreeObserver viewTreeObserver, j85 j85Var) {
        super(j, str, j2, h8cVar);
        this.V = viewTreeObserver;
        this.W = j85Var;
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

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a8b extends yv1 {
    public final /* synthetic */ boolean je;
    public final /* synthetic */ j8b ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8b(j8b j8bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = j8bVar;
        this.je = z;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.je) {
            return;
        }
        this.ke.show();
    }
}

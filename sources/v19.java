// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v19 implements jb9, ed {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ v19(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.e0();
    }
}

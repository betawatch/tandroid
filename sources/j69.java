// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j69 implements uf9, vd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ j69(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.N(i);
        return true;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.g0();
    }
}

// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd9 implements rm9, wd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ dd9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.N(i);
        return true;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.a.m0();
    }
}

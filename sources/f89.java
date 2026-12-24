// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f89 implements rh9, vd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ f89(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.N(i);
        return true;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        this.a.f0();
    }
}

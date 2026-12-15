// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f69 implements qf9, vd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ f69(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // qf9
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

// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i69 implements tf9, vd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ i69(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // tf9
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

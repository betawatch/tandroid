// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l69 implements wf9, vd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ l69(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // wf9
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

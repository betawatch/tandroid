// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz8 implements k99, fe {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ sz8(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        this.a.f0();
    }
}

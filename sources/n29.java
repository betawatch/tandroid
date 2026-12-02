// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n29 implements cc9, md {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ n29(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.f0();
    }
}

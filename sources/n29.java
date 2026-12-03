// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n29 implements cc9, nd {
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

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.f0();
    }
}

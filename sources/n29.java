// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

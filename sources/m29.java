// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m29 implements bc9, md {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ m29(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // bc9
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

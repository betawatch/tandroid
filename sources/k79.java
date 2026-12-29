// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k79 implements sg9, re {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ k79(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.b0(i);
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.n0();
    }
}

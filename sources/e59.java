// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e59 implements oe9, ud {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ e59(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.N(i);
        return true;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        this.a.g0();
    }
}

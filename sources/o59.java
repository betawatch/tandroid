// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o59 implements xe9, vd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ o59(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.a.f0();
    }
}

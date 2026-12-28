// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s59 implements af9, re {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ s59(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // af9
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

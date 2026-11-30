// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz8 implements b99, ed {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ jz8(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        this.a.d0();
    }
}

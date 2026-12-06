// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e49 implements sd9, td {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ e49(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.a.f0();
    }
}

// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c29 implements hb9, te {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ c29(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.i0(i);
        return true;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.m0();
    }
}

// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n29 implements cc9, md {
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

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.f0();
    }
}

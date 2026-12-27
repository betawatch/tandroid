// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se9 implements eo9, ve {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ se9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.N(i);
        return true;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.n0();
    }
}

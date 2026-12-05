// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v39 implements jd9, nd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ v39(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.f0();
    }
}

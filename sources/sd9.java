// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd9 implements fn9, ve {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ sd9(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // fn9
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

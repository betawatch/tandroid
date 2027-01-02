// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty8 implements q79, te {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ ty8(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.g0(i);
        return true;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.a.l0();
    }
}

// default package

import android.view.View;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s09 implements ha9, fd {
    public final /* synthetic */ ProxyListActivity a;

    public /* synthetic */ s09(ProxyListActivity proxyListActivity) {
        this.a = proxyListActivity;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        ProxyListActivity proxyListActivity = this.a;
        if (i < proxyListActivity.n || i >= proxyListActivity.r) {
            return false;
        }
        proxyListActivity.a.P(i);
        return true;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        this.a.e0();
    }
}

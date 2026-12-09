// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e2e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ l2e a;

    public e2e(l2e l2eVar) {
        this.a = l2eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        l2e l2eVar = this.a;
        synchronized (l2eVar.h) {
            if (l2eVar.d == null || l2eVar.e == null) {
                return;
            }
            l2e.j.b("the network is lost", new Object[0]);
            if (l2eVar.e.remove(network)) {
                l2eVar.d.remove(network);
            }
            l2eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        l2e l2eVar = this.a;
        synchronized (l2eVar.h) {
            if (l2eVar.d == null || l2eVar.e == null) {
                return;
            }
            l2e.j.b("all networks are unavailable.", new Object[0]);
            l2eVar.d.clear();
            l2eVar.e.clear();
            l2eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

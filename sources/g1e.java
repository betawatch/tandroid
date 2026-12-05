// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g1e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ n1e a;

    public g1e(n1e n1eVar) {
        this.a = n1eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        n1e n1eVar = this.a;
        synchronized (n1eVar.h) {
            if (n1eVar.d == null || n1eVar.e == null) {
                return;
            }
            n1e.j.b("the network is lost", new Object[0]);
            if (n1eVar.e.remove(network)) {
                n1eVar.d.remove(network);
            }
            n1eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        n1e n1eVar = this.a;
        synchronized (n1eVar.h) {
            if (n1eVar.d == null || n1eVar.e == null) {
                return;
            }
            n1e.j.b("all networks are unavailable.", new Object[0]);
            n1eVar.d.clear();
            n1eVar.e.clear();
            n1eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

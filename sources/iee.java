// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iee extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ pee a;

    public iee(pee peeVar) {
        this.a = peeVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        pee peeVar = this.a;
        synchronized (peeVar.h) {
            if (peeVar.d == null || peeVar.e == null) {
                return;
            }
            pee.j.b("the network is lost", new Object[0]);
            if (peeVar.e.remove(network)) {
                peeVar.d.remove(network);
            }
            peeVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        pee peeVar = this.a;
        synchronized (peeVar.h) {
            if (peeVar.d == null || peeVar.e == null) {
                return;
            }
            pee.j.b("all networks are unavailable.", new Object[0]);
            peeVar.d.clear();
            peeVar.e.clear();
            peeVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

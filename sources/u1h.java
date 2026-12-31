// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u1h extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ b2h a;

    public u1h(b2h b2hVar) {
        this.a = b2hVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        b2h b2hVar = this.a;
        synchronized (b2hVar.h) {
            if (b2hVar.d == null || b2hVar.e == null) {
                return;
            }
            b2h.j.b("the network is lost", new Object[0]);
            if (b2hVar.e.remove(network)) {
                b2hVar.d.remove(network);
            }
            b2hVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        b2h b2hVar = this.a;
        synchronized (b2hVar.h) {
            if (b2hVar.d == null || b2hVar.e == null) {
                return;
            }
            b2h.j.b("all networks are unavailable.", new Object[0]);
            b2hVar.d.clear();
            b2hVar.e.clear();
            b2hVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

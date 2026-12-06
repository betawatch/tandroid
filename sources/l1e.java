// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l1e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ s1e a;

    public l1e(s1e s1eVar) {
        this.a = s1eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        s1e s1eVar = this.a;
        synchronized (s1eVar.h) {
            if (s1eVar.d == null || s1eVar.e == null) {
                return;
            }
            s1e.j.b("the network is lost", new Object[0]);
            if (s1eVar.e.remove(network)) {
                s1eVar.d.remove(network);
            }
            s1eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        s1e s1eVar = this.a;
        synchronized (s1eVar.h) {
            if (s1eVar.d == null || s1eVar.e == null) {
                return;
            }
            s1e.j.b("all networks are unavailable.", new Object[0]);
            s1eVar.d.clear();
            s1eVar.e.clear();
            s1eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

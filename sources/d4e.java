// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d4e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ k4e a;

    public d4e(k4e k4eVar) {
        this.a = k4eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        k4e k4eVar = this.a;
        synchronized (k4eVar.h) {
            if (k4eVar.d == null || k4eVar.e == null) {
                return;
            }
            k4e.j.b("the network is lost", new Object[0]);
            if (k4eVar.e.remove(network)) {
                k4eVar.d.remove(network);
            }
            k4eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        k4e k4eVar = this.a;
        synchronized (k4eVar.h) {
            if (k4eVar.d == null || k4eVar.e == null) {
                return;
            }
            k4e.j.b("all networks are unavailable.", new Object[0]);
            k4eVar.d.clear();
            k4eVar.e.clear();
            k4eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

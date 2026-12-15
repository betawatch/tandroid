// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b4e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ i4e a;

    public b4e(i4e i4eVar) {
        this.a = i4eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        i4e i4eVar = this.a;
        synchronized (i4eVar.h) {
            if (i4eVar.d == null || i4eVar.e == null) {
                return;
            }
            i4e.j.b("the network is lost", new Object[0]);
            if (i4eVar.e.remove(network)) {
                i4eVar.d.remove(network);
            }
            i4eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        i4e i4eVar = this.a;
        synchronized (i4eVar.h) {
            if (i4eVar.d == null || i4eVar.e == null) {
                return;
            }
            i4e.j.b("all networks are unavailable.", new Object[0]);
            i4eVar.d.clear();
            i4eVar.e.clear();
            i4eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

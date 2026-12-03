// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qzd extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ xzd a;

    public qzd(xzd xzdVar) {
        this.a = xzdVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        xzd xzdVar = this.a;
        synchronized (xzdVar.h) {
            if (xzdVar.d == null || xzdVar.e == null) {
                return;
            }
            xzd.j.b("the network is lost", new Object[0]);
            if (xzdVar.e.remove(network)) {
                xzdVar.d.remove(network);
            }
            xzdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        xzd xzdVar = this.a;
        synchronized (xzdVar.h) {
            if (xzdVar.d == null || xzdVar.e == null) {
                return;
            }
            xzd.j.b("all networks are unavailable.", new Object[0]);
            xzdVar.d.clear();
            xzdVar.e.clear();
            xzdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

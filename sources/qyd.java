// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qyd extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ xyd a;

    public qyd(xyd xydVar) {
        this.a = xydVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        xyd xydVar = this.a;
        synchronized (xydVar.h) {
            if (xydVar.d == null || xydVar.e == null) {
                return;
            }
            xyd.j.b("the network is lost", new Object[0]);
            if (xydVar.e.remove(network)) {
                xydVar.d.remove(network);
            }
            xydVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        xyd xydVar = this.a;
        synchronized (xydVar.h) {
            if (xydVar.d == null || xydVar.e == null) {
                return;
            }
            xyd.j.b("all networks are unavailable.", new Object[0]);
            xydVar.d.clear();
            xydVar.e.clear();
            xydVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

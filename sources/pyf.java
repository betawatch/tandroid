// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pyf extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ wyf a;

    public pyf(wyf wyfVar) {
        this.a = wyfVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        wyf wyfVar = this.a;
        synchronized (wyfVar.h) {
            if (wyfVar.d == null || wyfVar.e == null) {
                return;
            }
            wyf.j.b("the network is lost", new Object[0]);
            if (wyfVar.e.remove(network)) {
                wyfVar.d.remove(network);
            }
            wyfVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        wyf wyfVar = this.a;
        synchronized (wyfVar.h) {
            if (wyfVar.d == null || wyfVar.e == null) {
                return;
            }
            wyf.j.b("all networks are unavailable.", new Object[0]);
            wyfVar.d.clear();
            wyfVar.e.clear();
            wyfVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

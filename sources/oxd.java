// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oxd extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ vxd a;

    public oxd(vxd vxdVar) {
        this.a = vxdVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        vxd vxdVar = this.a;
        synchronized (vxdVar.h) {
            if (vxdVar.d == null || vxdVar.e == null) {
                return;
            }
            vxd.j.b("the network is lost", new Object[0]);
            if (vxdVar.e.remove(network)) {
                vxdVar.d.remove(network);
            }
            vxdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        vxd vxdVar = this.a;
        synchronized (vxdVar.h) {
            if (vxdVar.d == null || vxdVar.e == null) {
                return;
            }
            vxd.j.b("all networks are unavailable.", new Object[0]);
            vxdVar.d.clear();
            vxdVar.e.clear();
            vxdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

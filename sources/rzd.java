// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rzd extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ yzd a;

    public rzd(yzd yzdVar) {
        this.a = yzdVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        yzd yzdVar = this.a;
        synchronized (yzdVar.h) {
            if (yzdVar.d == null || yzdVar.e == null) {
                return;
            }
            yzd.j.b("the network is lost", new Object[0]);
            if (yzdVar.e.remove(network)) {
                yzdVar.d.remove(network);
            }
            yzdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        yzd yzdVar = this.a;
        synchronized (yzdVar.h) {
            if (yzdVar.d == null || yzdVar.e == null) {
                return;
            }
            yzd.j.b("all networks are unavailable.", new Object[0]);
            yzdVar.d.clear();
            yzdVar.e.clear();
            yzdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lqg extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ sqg a;

    public lqg(sqg sqgVar) {
        this.a = sqgVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        sqg sqgVar = this.a;
        synchronized (sqgVar.h) {
            if (sqgVar.d == null || sqgVar.e == null) {
                return;
            }
            sqg.j.b("the network is lost", new Object[0]);
            if (sqgVar.e.remove(network)) {
                sqgVar.d.remove(network);
            }
            sqgVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        sqg sqgVar = this.a;
        synchronized (sqgVar.h) {
            if (sqgVar.d == null || sqgVar.e == null) {
                return;
            }
            sqg.j.b("all networks are unavailable.", new Object[0]);
            sqgVar.d.clear();
            sqgVar.e.clear();
            sqgVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

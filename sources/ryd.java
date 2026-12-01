// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ryd extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ yyd a;

    public ryd(yyd yydVar) {
        this.a = yydVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        yyd yydVar = this.a;
        synchronized (yydVar.h) {
            if (yydVar.d == null || yydVar.e == null) {
                return;
            }
            yyd.j.b("the network is lost", new Object[0]);
            if (yydVar.e.remove(network)) {
                yydVar.d.remove(network);
            }
            yydVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        yyd yydVar = this.a;
        synchronized (yydVar.h) {
            if (yydVar.d == null || yydVar.e == null) {
                return;
            }
            yyd.j.b("all networks are unavailable.", new Object[0]);
            yydVar.d.clear();
            yydVar.e.clear();
            yydVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

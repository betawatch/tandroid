// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

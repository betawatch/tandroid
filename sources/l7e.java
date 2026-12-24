// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class l7e extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ s7e a;

    public l7e(s7e s7eVar) {
        this.a = s7eVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        s7e s7eVar = this.a;
        synchronized (s7eVar.h) {
            if (s7eVar.d == null || s7eVar.e == null) {
                return;
            }
            s7e.j.b("the network is lost", new Object[0]);
            if (s7eVar.e.remove(network)) {
                s7eVar.d.remove(network);
            }
            s7eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        s7e s7eVar = this.a;
        synchronized (s7eVar.h) {
            if (s7eVar.d == null || s7eVar.e == null) {
                return;
            }
            s7e.j.b("all networks are unavailable.", new Object[0]);
            s7eVar.d.clear();
            s7eVar.e.clear();
            s7eVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

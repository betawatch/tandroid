// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gug extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ nug a;

    public gug(nug nugVar) {
        this.a = nugVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        nug nugVar = this.a;
        synchronized (nugVar.h) {
            if (nugVar.d == null || nugVar.e == null) {
                return;
            }
            nug.j.b("the network is lost", new Object[0]);
            if (nugVar.e.remove(network)) {
                nugVar.d.remove(network);
            }
            nugVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        nug nugVar = this.a;
        synchronized (nugVar.h) {
            if (nugVar.d == null || nugVar.e == null) {
                return;
            }
            nug.j.b("all networks are unavailable.", new Object[0]);
            nugVar.d.clear();
            nugVar.e.clear();
            nugVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

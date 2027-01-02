// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n1h extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ u1h a;

    public n1h(u1h u1hVar) {
        this.a = u1hVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        u1h u1hVar = this.a;
        synchronized (u1hVar.h) {
            if (u1hVar.d == null || u1hVar.e == null) {
                return;
            }
            u1h.j.b("the network is lost", new Object[0]);
            if (u1hVar.e.remove(network)) {
                u1hVar.d.remove(network);
            }
            u1hVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        u1h u1hVar = this.a;
        synchronized (u1hVar.h) {
            if (u1hVar.d == null || u1hVar.e == null) {
                return;
            }
            u1h.j.b("all networks are unavailable.", new Object[0]);
            u1hVar.d.clear();
            u1hVar.e.clear();
            u1hVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

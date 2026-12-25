// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pfe extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ wfe a;

    public pfe(wfe wfeVar) {
        this.a = wfeVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        wfe wfeVar = this.a;
        synchronized (wfeVar.h) {
            if (wfeVar.d == null || wfeVar.e == null) {
                return;
            }
            wfe.j.b("the network is lost", new Object[0]);
            if (wfeVar.e.remove(network)) {
                wfeVar.d.remove(network);
            }
            wfeVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        wfe wfeVar = this.a;
        synchronized (wfeVar.h) {
            if (wfeVar.d == null || wfeVar.e == null) {
                return;
            }
            wfe.j.b("all networks are unavailable.", new Object[0]);
            wfeVar.d.clear();
            wfeVar.e.clear();
            wfeVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

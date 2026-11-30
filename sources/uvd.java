// default package

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uvd extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ bwd a;

    public uvd(bwd bwdVar) {
        this.a = bwdVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        bwd bwdVar = this.a;
        synchronized (bwdVar.h) {
            if (bwdVar.d == null || bwdVar.e == null) {
                return;
            }
            bwd.j.b("the network is lost", new Object[0]);
            if (bwdVar.e.remove(network)) {
                bwdVar.d.remove(network);
            }
            bwdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        bwd bwdVar = this.a;
        synchronized (bwdVar.h) {
            if (bwdVar.d == null || bwdVar.e == null) {
                return;
            }
            bwd.j.b("all networks are unavailable.", new Object[0]);
            bwdVar.d.clear();
            bwdVar.e.clear();
            bwdVar.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

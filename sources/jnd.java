// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jnd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ znd b;
    public final /* synthetic */ int c;

    public /* synthetic */ jnd(znd zndVar, int i, byte b) {
        this.a = b;
        this.b = zndVar;
        this.c = i;
    }

    private final void a() {
        znd zndVar = this.b;
        god godVar = zndVar.c;
        godVar.y = -1;
        godVar.z = -1;
        godVar.u = null;
        godVar.v = null;
        godVar.w = 0.0d;
        godVar.j();
        godVar.x = false;
        godVar.A = null;
        god godVar2 = zndVar.c;
        godVar2.G = (byte) 1;
        int i = this.c;
        synchronized (godVar2.F) {
            Iterator it = zndVar.c.F.iterator();
            while (it.hasNext()) {
                nhd nhdVar = ((red) it.next()).a.e;
                if (nhdVar != null) {
                    try {
                        gt2 gt2Var = new gt2(i, null, null);
                        chd chdVar = (chd) nhdVar;
                        Parcel R = chdVar.R();
                        ppd.c(R, gt2Var);
                        chdVar.V(R, 3);
                    } catch (RemoteException e) {
                        od1.m.a(e, "Unable to call %s on %s.", "onDisconnected", nhd.class.getSimpleName());
                    }
                }
            }
        }
        zndVar.c.h();
        god godVar3 = zndVar.c;
        ea6 ea6Var = h44.I(godVar3.g, godVar3.l, "castDeviceControllerListenerKey").b;
        r0f.i(ea6Var, "Key must not be null");
        godVar3.c(ea6Var, 8415);
    }

    private final void b() {
        znd zndVar = this.b;
        int i = this.c;
        god godVar = zndVar.c;
        if (i == 0) {
            godVar.G = (byte) 2;
            godVar.n = true;
            godVar.o = true;
            synchronized (godVar.F) {
                Iterator it = zndVar.c.F.iterator();
                while (it.hasNext()) {
                    ((red) it.next()).a();
                }
            }
            return;
        }
        godVar.G = (byte) 1;
        synchronized (godVar.F) {
            Iterator it2 = zndVar.c.F.iterator();
            while (it2.hasNext()) {
                nhd nhdVar = ((red) it2.next()).a.e;
                if (nhdVar != null) {
                    try {
                        gt2 gt2Var = new gt2(i, null, null);
                        chd chdVar = (chd) nhdVar;
                        Parcel R = chdVar.R();
                        ppd.c(R, gt2Var);
                        chdVar.V(R, 3);
                    } catch (RemoteException e) {
                        od1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", nhd.class.getSimpleName());
                    }
                }
            }
        }
        zndVar.c.h();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            case 2:
                this.b.c.E.b(this.c);
                return;
            default:
                znd zndVar = this.b;
                god godVar = zndVar.c;
                godVar.G = (byte) 3;
                int i = this.c;
                synchronized (godVar.F) {
                    Iterator it = zndVar.c.F.iterator();
                    while (it.hasNext()) {
                        nhd nhdVar = ((red) it.next()).a.e;
                        if (nhdVar != null) {
                            try {
                                chd chdVar = (chd) nhdVar;
                                Parcel R = chdVar.R();
                                R.writeInt(i);
                                chdVar.V(R, 2);
                            } catch (RemoteException e) {
                                od1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", nhd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

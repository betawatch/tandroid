// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class u6e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k7e b;
    public final /* synthetic */ int c;

    public /* synthetic */ u6e(k7e k7eVar, int i, byte b) {
        this.a = b;
        this.b = k7eVar;
        this.c = i;
    }

    private final void a() {
        k7e k7eVar = this.b;
        r7e r7eVar = k7eVar.c;
        r7eVar.y = -1;
        r7eVar.z = -1;
        r7eVar.u = null;
        r7eVar.v = null;
        r7eVar.w = 0.0d;
        r7eVar.j();
        r7eVar.x = false;
        r7eVar.A = null;
        r7e r7eVar2 = k7eVar.c;
        r7eVar2.G = (byte) 1;
        int i = this.c;
        synchronized (r7eVar2.F) {
            Iterator it = k7eVar.c.F.iterator();
            while (it.hasNext()) {
                a1e a1eVar = ((hyd) it.next()).a.e;
                if (a1eVar != null) {
                    try {
                        vx2 vx2Var = new vx2(i, null, null);
                        p0e p0eVar = (p0e) a1eVar;
                        Parcel R = p0eVar.R();
                        a9e.c(R, vx2Var);
                        p0eVar.V(R, 3);
                    } catch (RemoteException e) {
                        rg1.m.a(e, "Unable to call %s on %s.", "onDisconnected", a1e.class.getSimpleName());
                    }
                }
            }
        }
        k7eVar.c.h();
        r7e r7eVar3 = k7eVar.c;
        el6 el6Var = oo4.m(r7eVar3.g, r7eVar3.l, "castDeviceControllerListenerKey").b;
        zkf.i(el6Var, "Key must not be null");
        r7eVar3.c(el6Var, 8415);
    }

    private final void b() {
        k7e k7eVar = this.b;
        int i = this.c;
        r7e r7eVar = k7eVar.c;
        if (i == 0) {
            r7eVar.G = (byte) 2;
            r7eVar.n = true;
            r7eVar.o = true;
            synchronized (r7eVar.F) {
                Iterator it = k7eVar.c.F.iterator();
                while (it.hasNext()) {
                    ((hyd) it.next()).a();
                }
            }
            return;
        }
        r7eVar.G = (byte) 1;
        synchronized (r7eVar.F) {
            Iterator it2 = k7eVar.c.F.iterator();
            while (it2.hasNext()) {
                a1e a1eVar = ((hyd) it2.next()).a.e;
                if (a1eVar != null) {
                    try {
                        vx2 vx2Var = new vx2(i, null, null);
                        p0e p0eVar = (p0e) a1eVar;
                        Parcel R = p0eVar.R();
                        a9e.c(R, vx2Var);
                        p0eVar.V(R, 3);
                    } catch (RemoteException e) {
                        rg1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", a1e.class.getSimpleName());
                    }
                }
            }
        }
        k7eVar.c.h();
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
                k7e k7eVar = this.b;
                r7e r7eVar = k7eVar.c;
                r7eVar.G = (byte) 3;
                int i = this.c;
                synchronized (r7eVar.F) {
                    Iterator it = k7eVar.c.F.iterator();
                    while (it.hasNext()) {
                        a1e a1eVar = ((hyd) it.next()).a.e;
                        if (a1eVar != null) {
                            try {
                                p0e p0eVar = (p0e) a1eVar;
                                Parcel R = p0eVar.R();
                                R.writeInt(i);
                                p0eVar.V(R, 2);
                            } catch (RemoteException e) {
                                rg1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", a1e.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

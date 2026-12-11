// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class urd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksd b;
    public final /* synthetic */ int c;

    public /* synthetic */ urd(ksd ksdVar, int i, byte b) {
        this.a = b;
        this.b = ksdVar;
        this.c = i;
    }

    private final void a() {
        ksd ksdVar = this.b;
        rsd rsdVar = ksdVar.c;
        rsdVar.y = -1;
        rsdVar.z = -1;
        rsdVar.u = null;
        rsdVar.v = null;
        rsdVar.w = 0.0d;
        rsdVar.j();
        rsdVar.x = false;
        rsdVar.A = null;
        rsd rsdVar2 = ksdVar.c;
        rsdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (rsdVar2.F) {
            Iterator it = ksdVar.c.F.iterator();
            while (it.hasNext()) {
                wld wldVar = ((zid) it.next()).a.e;
                if (wldVar != null) {
                    try {
                        av2 av2Var = new av2(i, null, null);
                        lld lldVar = (lld) wldVar;
                        Parcel R = lldVar.R();
                        ztd.c(R, av2Var);
                        lldVar.V(R, 3);
                    } catch (RemoteException e) {
                        we1.m.a(e, "Unable to call %s on %s.", "onDisconnected", wld.class.getSimpleName());
                    }
                }
            }
        }
        ksdVar.c.h();
        rsd rsdVar3 = ksdVar.c;
        qd6 qd6Var = av4.R(rsdVar3.g, rsdVar3.l, "castDeviceControllerListenerKey").b;
        f5f.i(qd6Var, "Key must not be null");
        rsdVar3.c(qd6Var, 8415);
    }

    private final void b() {
        ksd ksdVar = this.b;
        int i = this.c;
        rsd rsdVar = ksdVar.c;
        if (i == 0) {
            rsdVar.G = (byte) 2;
            rsdVar.n = true;
            rsdVar.o = true;
            synchronized (rsdVar.F) {
                Iterator it = ksdVar.c.F.iterator();
                while (it.hasNext()) {
                    ((zid) it.next()).a();
                }
            }
            return;
        }
        rsdVar.G = (byte) 1;
        synchronized (rsdVar.F) {
            Iterator it2 = ksdVar.c.F.iterator();
            while (it2.hasNext()) {
                wld wldVar = ((zid) it2.next()).a.e;
                if (wldVar != null) {
                    try {
                        av2 av2Var = new av2(i, null, null);
                        lld lldVar = (lld) wldVar;
                        Parcel R = lldVar.R();
                        ztd.c(R, av2Var);
                        lldVar.V(R, 3);
                    } catch (RemoteException e) {
                        we1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", wld.class.getSimpleName());
                    }
                }
            }
        }
        ksdVar.c.h();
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
                ksd ksdVar = this.b;
                rsd rsdVar = ksdVar.c;
                rsdVar.G = (byte) 3;
                int i = this.c;
                synchronized (rsdVar.F) {
                    Iterator it = ksdVar.c.F.iterator();
                    while (it.hasNext()) {
                        wld wldVar = ((zid) it.next()).a.e;
                        if (wldVar != null) {
                            try {
                                lld lldVar = (lld) wldVar;
                                Parcel R = lldVar.R();
                                R.writeInt(i);
                                lldVar.V(R, 2);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", wld.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

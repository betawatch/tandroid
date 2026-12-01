// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dpd b;
    public final /* synthetic */ int c;

    public /* synthetic */ nod(dpd dpdVar, int i, byte b) {
        this.a = b;
        this.b = dpdVar;
        this.c = i;
    }

    private final void a() {
        dpd dpdVar = this.b;
        kpd kpdVar = dpdVar.c;
        kpdVar.y = -1;
        kpdVar.z = -1;
        kpdVar.u = null;
        kpdVar.v = null;
        kpdVar.w = 0.0d;
        kpdVar.j();
        kpdVar.x = false;
        kpdVar.A = null;
        kpd kpdVar2 = dpdVar.c;
        kpdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (kpdVar2.F) {
            Iterator it = dpdVar.c.F.iterator();
            while (it.hasNext()) {
                qid qidVar = ((ufd) it.next()).a.e;
                if (qidVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        fid fidVar = (fid) qidVar;
                        Parcel R = fidVar.R();
                        sqd.c(R, zt2Var);
                        fidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onDisconnected", qid.class.getSimpleName());
                    }
                }
            }
        }
        dpdVar.c.h();
        kpd kpdVar3 = dpdVar.c;
        cb6 cb6Var = fo3.z(kpdVar3.g, kpdVar3.l, "castDeviceControllerListenerKey").b;
        w1f.i(cb6Var, "Key must not be null");
        kpdVar3.c(cb6Var, 8415);
    }

    private final void b() {
        dpd dpdVar = this.b;
        int i = this.c;
        kpd kpdVar = dpdVar.c;
        if (i == 0) {
            kpdVar.G = (byte) 2;
            kpdVar.n = true;
            kpdVar.o = true;
            synchronized (kpdVar.F) {
                Iterator it = dpdVar.c.F.iterator();
                while (it.hasNext()) {
                    ((ufd) it.next()).a();
                }
            }
            return;
        }
        kpdVar.G = (byte) 1;
        synchronized (kpdVar.F) {
            Iterator it2 = dpdVar.c.F.iterator();
            while (it2.hasNext()) {
                qid qidVar = ((ufd) it2.next()).a.e;
                if (qidVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        fid fidVar = (fid) qidVar;
                        Parcel R = fidVar.R();
                        sqd.c(R, zt2Var);
                        fidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", qid.class.getSimpleName());
                    }
                }
            }
        }
        dpdVar.c.h();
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
                dpd dpdVar = this.b;
                kpd kpdVar = dpdVar.c;
                kpdVar.G = (byte) 3;
                int i = this.c;
                synchronized (kpdVar.F) {
                    Iterator it = dpdVar.c.F.iterator();
                    while (it.hasNext()) {
                        qid qidVar = ((ufd) it.next()).a.e;
                        if (qidVar != null) {
                            try {
                                fid fidVar = (fid) qidVar;
                                Parcel R = fidVar.R();
                                R.writeInt(i);
                                fidVar.V(R, 2);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", qid.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

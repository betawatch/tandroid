// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class npd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dqd b;
    public final /* synthetic */ int c;

    public /* synthetic */ npd(dqd dqdVar, int i, byte b) {
        this.a = b;
        this.b = dqdVar;
        this.c = i;
    }

    private final void a() {
        dqd dqdVar = this.b;
        kqd kqdVar = dqdVar.c;
        kqdVar.y = -1;
        kqdVar.z = -1;
        kqdVar.u = null;
        kqdVar.v = null;
        kqdVar.w = 0.0d;
        kqdVar.j();
        kqdVar.x = false;
        kqdVar.A = null;
        kqd kqdVar2 = dqdVar.c;
        kqdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (kqdVar2.F) {
            Iterator it = dqdVar.c.F.iterator();
            while (it.hasNext()) {
                pjd pjdVar = ((tgd) it.next()).a.e;
                if (pjdVar != null) {
                    try {
                        su2 su2Var = new su2(i, null, null);
                        ejd ejdVar = (ejd) pjdVar;
                        Parcel R = ejdVar.R();
                        srd.c(R, su2Var);
                        ejdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onDisconnected", pjd.class.getSimpleName());
                    }
                }
            }
        }
        dqdVar.c.h();
        kqd kqdVar3 = dqdVar.c;
        xb6 xb6Var = ap3.C(kqdVar3.g, kqdVar3.l, "castDeviceControllerListenerKey").b;
        u2f.i(xb6Var, "Key must not be null");
        kqdVar3.c(xb6Var, 8415);
    }

    private final void b() {
        dqd dqdVar = this.b;
        int i = this.c;
        kqd kqdVar = dqdVar.c;
        if (i == 0) {
            kqdVar.G = (byte) 2;
            kqdVar.n = true;
            kqdVar.o = true;
            synchronized (kqdVar.F) {
                Iterator it = dqdVar.c.F.iterator();
                while (it.hasNext()) {
                    ((tgd) it.next()).a();
                }
            }
            return;
        }
        kqdVar.G = (byte) 1;
        synchronized (kqdVar.F) {
            Iterator it2 = dqdVar.c.F.iterator();
            while (it2.hasNext()) {
                pjd pjdVar = ((tgd) it2.next()).a.e;
                if (pjdVar != null) {
                    try {
                        su2 su2Var = new su2(i, null, null);
                        ejd ejdVar = (ejd) pjdVar;
                        Parcel R = ejdVar.R();
                        srd.c(R, su2Var);
                        ejdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", pjd.class.getSimpleName());
                    }
                }
            }
        }
        dqdVar.c.h();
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
                dqd dqdVar = this.b;
                kqd kqdVar = dqdVar.c;
                kqdVar.G = (byte) 3;
                int i = this.c;
                synchronized (kqdVar.F) {
                    Iterator it = dqdVar.c.F.iterator();
                    while (it.hasNext()) {
                        pjd pjdVar = ((tgd) it.next()).a.e;
                        if (pjdVar != null) {
                            try {
                                ejd ejdVar = (ejd) pjdVar;
                                Parcel R = ejdVar.R();
                                R.writeInt(i);
                                ejdVar.V(R, 2);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", pjd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

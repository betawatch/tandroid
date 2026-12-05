// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class drd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ trd b;
    public final /* synthetic */ int c;

    public /* synthetic */ drd(trd trdVar, int i, byte b) {
        this.a = b;
        this.b = trdVar;
        this.c = i;
    }

    private final void a() {
        trd trdVar = this.b;
        asd asdVar = trdVar.c;
        asdVar.y = -1;
        asdVar.z = -1;
        asdVar.u = null;
        asdVar.v = null;
        asdVar.w = 0.0d;
        asdVar.j();
        asdVar.x = false;
        asdVar.A = null;
        asd asdVar2 = trdVar.c;
        asdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (asdVar2.F) {
            Iterator it = trdVar.c.F.iterator();
            while (it.hasNext()) {
                fld fldVar = ((iid) it.next()).a.e;
                if (fldVar != null) {
                    try {
                        su2 su2Var = new su2(i, null, null);
                        ukd ukdVar = (ukd) fldVar;
                        Parcel R = ukdVar.R();
                        itd.c(R, su2Var);
                        ukdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onDisconnected", fld.class.getSimpleName());
                    }
                }
            }
        }
        trdVar.c.h();
        asd asdVar3 = trdVar.c;
        hc6 hc6Var = ap3.u(asdVar3.g, asdVar3.l, "castDeviceControllerListenerKey").b;
        n4f.i(hc6Var, "Key must not be null");
        asdVar3.c(hc6Var, 8415);
    }

    private final void b() {
        trd trdVar = this.b;
        int i = this.c;
        asd asdVar = trdVar.c;
        if (i == 0) {
            asdVar.G = (byte) 2;
            asdVar.n = true;
            asdVar.o = true;
            synchronized (asdVar.F) {
                Iterator it = trdVar.c.F.iterator();
                while (it.hasNext()) {
                    ((iid) it.next()).a();
                }
            }
            return;
        }
        asdVar.G = (byte) 1;
        synchronized (asdVar.F) {
            Iterator it2 = trdVar.c.F.iterator();
            while (it2.hasNext()) {
                fld fldVar = ((iid) it2.next()).a.e;
                if (fldVar != null) {
                    try {
                        su2 su2Var = new su2(i, null, null);
                        ukd ukdVar = (ukd) fldVar;
                        Parcel R = ukdVar.R();
                        itd.c(R, su2Var);
                        ukdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", fld.class.getSimpleName());
                    }
                }
            }
        }
        trdVar.c.h();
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
                trd trdVar = this.b;
                asd asdVar = trdVar.c;
                asdVar.G = (byte) 3;
                int i = this.c;
                synchronized (asdVar.F) {
                    Iterator it = trdVar.c.F.iterator();
                    while (it.hasNext()) {
                        fld fldVar = ((iid) it.next()).a.e;
                        if (fldVar != null) {
                            try {
                                ukd ukdVar = (ukd) fldVar;
                                Parcel R = ukdVar.R();
                                R.writeInt(i);
                                ukdVar.V(R, 2);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", fld.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

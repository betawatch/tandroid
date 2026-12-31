// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class srg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ isg b;
    public final /* synthetic */ int c;

    public /* synthetic */ srg(isg isgVar, int i, byte b) {
        this.a = b;
        this.b = isgVar;
        this.c = i;
    }

    private final void a() {
        isg isgVar = this.b;
        psg psgVar = isgVar.c;
        psgVar.y = -1;
        psgVar.z = -1;
        psgVar.u = null;
        psgVar.v = null;
        psgVar.w = 0.0d;
        psgVar.j();
        psgVar.x = false;
        psgVar.A = null;
        psg psgVar2 = isgVar.c;
        psgVar2.G = (byte) 1;
        int i = this.c;
        synchronized (psgVar2.F) {
            Iterator it = isgVar.c.F.iterator();
            while (it.hasNext()) {
                xlg xlgVar = ((ejg) it.next()).a.e;
                if (xlgVar != null) {
                    try {
                        gt2 gt2Var = new gt2(i, null, null);
                        mlg mlgVar = (mlg) xlgVar;
                        Parcel R = mlgVar.R();
                        ytg.c(R, gt2Var);
                        mlgVar.V(R, 3);
                    } catch (RemoteException e) {
                        oe1.m.a(e, "Unable to call %s on %s.", "onDisconnected", xlg.class.getSimpleName());
                    }
                }
            }
        }
        isgVar.c.h();
        psg psgVar3 = isgVar.c;
        jb6 jb6Var = bn3.j(psgVar3.g, psgVar3.l, "castDeviceControllerListenerKey").b;
        z6i.i(jb6Var, "Key must not be null");
        psgVar3.c(jb6Var, 8415);
    }

    private final void b() {
        isg isgVar = this.b;
        int i = this.c;
        psg psgVar = isgVar.c;
        if (i == 0) {
            psgVar.G = (byte) 2;
            psgVar.n = true;
            psgVar.o = true;
            synchronized (psgVar.F) {
                Iterator it = isgVar.c.F.iterator();
                while (it.hasNext()) {
                    ((ejg) it.next()).a();
                }
            }
            return;
        }
        psgVar.G = (byte) 1;
        synchronized (psgVar.F) {
            Iterator it2 = isgVar.c.F.iterator();
            while (it2.hasNext()) {
                xlg xlgVar = ((ejg) it2.next()).a.e;
                if (xlgVar != null) {
                    try {
                        gt2 gt2Var = new gt2(i, null, null);
                        mlg mlgVar = (mlg) xlgVar;
                        Parcel R = mlgVar.R();
                        ytg.c(R, gt2Var);
                        mlgVar.V(R, 3);
                    } catch (RemoteException e) {
                        oe1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", xlg.class.getSimpleName());
                    }
                }
            }
        }
        isgVar.c.h();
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
                isg isgVar = this.b;
                psg psgVar = isgVar.c;
                psgVar.G = (byte) 3;
                int i = this.c;
                synchronized (psgVar.F) {
                    Iterator it = isgVar.c.F.iterator();
                    while (it.hasNext()) {
                        xlg xlgVar = ((ejg) it.next()).a.e;
                        if (xlgVar != null) {
                            try {
                                mlg mlgVar = (mlg) xlgVar;
                                Parcel R = mlgVar.R();
                                R.writeInt(i);
                                mlgVar.V(R, 2);
                            } catch (RemoteException e) {
                                oe1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", xlg.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

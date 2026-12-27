// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class mof implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cpf b;
    public final /* synthetic */ int c;

    public /* synthetic */ mof(cpf cpfVar, int i, byte b) {
        this.a = b;
        this.b = cpfVar;
        this.c = i;
    }

    private final void a() {
        cpf cpfVar = this.b;
        jpf jpfVar = cpfVar.c;
        jpfVar.y = -1;
        jpfVar.z = -1;
        jpfVar.u = null;
        jpfVar.v = null;
        jpfVar.w = 0.0d;
        jpfVar.j();
        jpfVar.x = false;
        jpfVar.A = null;
        jpf jpfVar2 = cpfVar.c;
        jpfVar2.G = (byte) 1;
        int i = this.c;
        synchronized (jpfVar2.F) {
            Iterator it = cpfVar.c.F.iterator();
            while (it.hasNext()) {
                sif sifVar = ((zff) it.next()).a.e;
                if (sifVar != null) {
                    try {
                        mx2 mx2Var = new mx2(i, null, null);
                        hif hifVar = (hif) sifVar;
                        Parcel R = hifVar.R();
                        sqf.c(R, mx2Var);
                        hifVar.V(R, 3);
                    } catch (RemoteException e) {
                        kg1.m.a(e, "Unable to call %s on %s.", "onDisconnected", sif.class.getSimpleName());
                    }
                }
            }
        }
        cpfVar.c.h();
        jpf jpfVar3 = cpfVar.c;
        wk6 wk6Var = gk3.z(jpfVar3.g, jpfVar3.l, "castDeviceControllerListenerKey").b;
        t2h.i(wk6Var, "Key must not be null");
        jpfVar3.c(wk6Var, 8415);
    }

    private final void b() {
        cpf cpfVar = this.b;
        int i = this.c;
        jpf jpfVar = cpfVar.c;
        if (i == 0) {
            jpfVar.G = (byte) 2;
            jpfVar.n = true;
            jpfVar.o = true;
            synchronized (jpfVar.F) {
                Iterator it = cpfVar.c.F.iterator();
                while (it.hasNext()) {
                    ((zff) it.next()).a();
                }
            }
            return;
        }
        jpfVar.G = (byte) 1;
        synchronized (jpfVar.F) {
            Iterator it2 = cpfVar.c.F.iterator();
            while (it2.hasNext()) {
                sif sifVar = ((zff) it2.next()).a.e;
                if (sifVar != null) {
                    try {
                        mx2 mx2Var = new mx2(i, null, null);
                        hif hifVar = (hif) sifVar;
                        Parcel R = hifVar.R();
                        sqf.c(R, mx2Var);
                        hifVar.V(R, 3);
                    } catch (RemoteException e) {
                        kg1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", sif.class.getSimpleName());
                    }
                }
            }
        }
        cpfVar.c.h();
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
                cpf cpfVar = this.b;
                jpf jpfVar = cpfVar.c;
                jpfVar.G = (byte) 3;
                int i = this.c;
                synchronized (jpfVar.F) {
                    Iterator it = cpfVar.c.F.iterator();
                    while (it.hasNext()) {
                        sif sifVar = ((zff) it.next()).a.e;
                        if (sifVar != null) {
                            try {
                                hif hifVar = (hif) sifVar;
                                Parcel R = hifVar.R();
                                R.writeInt(i);
                                hifVar.V(R, 2);
                            } catch (RemoteException e) {
                                kg1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", sif.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

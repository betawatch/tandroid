// default package

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lrg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsg b;
    public final /* synthetic */ int c;

    public /* synthetic */ lrg(bsg bsgVar, int i, byte b) {
        this.a = b;
        this.b = bsgVar;
        this.c = i;
    }

    private final void a() {
        bsg bsgVar = this.b;
        isg isgVar = bsgVar.c;
        isgVar.y = -1;
        isgVar.z = -1;
        isgVar.u = null;
        isgVar.v = null;
        isgVar.w = 0.0d;
        isgVar.j();
        isgVar.x = false;
        isgVar.A = null;
        isg isgVar2 = bsgVar.c;
        isgVar2.G = (byte) 1;
        int i = this.c;
        synchronized (isgVar2.F) {
            Iterator it = bsgVar.c.F.iterator();
            while (it.hasNext()) {
                rlg rlgVar = ((yig) it.next()).a.e;
                if (rlgVar != null) {
                    try {
                        ks2 ks2Var = new ks2(i, null, null);
                        glg glgVar = (glg) rlgVar;
                        Parcel R = glgVar.R();
                        rtg.c(R, ks2Var);
                        glgVar.V(R, 3);
                    } catch (RemoteException e) {
                        ie1.m.a(e, "Unable to call %s on %s.", "onDisconnected", rlg.class.getSimpleName());
                    }
                }
            }
        }
        bsgVar.c.h();
        isg isgVar3 = bsgVar.c;
        g96 g96Var = ya3.F(isgVar3.g, isgVar3.l, "castDeviceControllerListenerKey").b;
        c7i.i(g96Var, "Key must not be null");
        isgVar3.c(g96Var, 8415);
    }

    private final void b() {
        bsg bsgVar = this.b;
        int i = this.c;
        isg isgVar = bsgVar.c;
        if (i == 0) {
            isgVar.G = (byte) 2;
            isgVar.n = true;
            isgVar.o = true;
            synchronized (isgVar.F) {
                Iterator it = bsgVar.c.F.iterator();
                while (it.hasNext()) {
                    ((yig) it.next()).a();
                }
            }
            return;
        }
        isgVar.G = (byte) 1;
        synchronized (isgVar.F) {
            Iterator it2 = bsgVar.c.F.iterator();
            while (it2.hasNext()) {
                rlg rlgVar = ((yig) it2.next()).a.e;
                if (rlgVar != null) {
                    try {
                        ks2 ks2Var = new ks2(i, null, null);
                        glg glgVar = (glg) rlgVar;
                        Parcel R = glgVar.R();
                        rtg.c(R, ks2Var);
                        glgVar.V(R, 3);
                    } catch (RemoteException e) {
                        ie1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", rlg.class.getSimpleName());
                    }
                }
            }
        }
        bsgVar.c.h();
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
                bsg bsgVar = this.b;
                isg isgVar = bsgVar.c;
                isgVar.G = (byte) 3;
                int i = this.c;
                synchronized (isgVar.F) {
                    Iterator it = bsgVar.c.F.iterator();
                    while (it.hasNext()) {
                        rlg rlgVar = ((yig) it.next()).a.e;
                        if (rlgVar != null) {
                            try {
                                glg glgVar = (glg) rlgVar;
                                Parcel R = glgVar.R();
                                R.writeInt(i);
                                glgVar.V(R, 2);
                            } catch (RemoteException e) {
                                ie1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", rlg.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}

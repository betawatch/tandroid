// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class c57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;

    public /* synthetic */ c57(i57 i57Var, byte b) {
        this.a = b;
        this.b = i57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.getClass();
                return;
            case 1:
                synchronized (i57Var.a) {
                    if (i57Var.v) {
                        return;
                    }
                    final hla R0 = i57Var.t.R0();
                    if (!i57Var.c.hasMessages(1)) {
                        hla hlaVar = i57Var.s.c;
                        pq8 pq8Var = R0.a;
                        int i = pq8Var.b;
                        pq8 pq8Var2 = hlaVar.a;
                        if (i == pq8Var2.b && pq8Var.e == pq8Var2.e && pq8Var.h == pq8Var2.h && pq8Var.i == pq8Var2.i) {
                            b57 b57Var = i57Var.g.b;
                            lv5 M = b57Var.M();
                            for (int i2 = 0; i2 < M.size(); i2++) {
                                final g47 g47Var = (g47) M.get(i2);
                                b57Var.C0();
                                final boolean b0 = b57Var.b0(g47Var, 16);
                                final boolean b02 = b57Var.b0(g47Var, 17);
                                i57Var.c(g47Var, new h57() { // from class: d57
                                    @Override // h57
                                    public final void d(f47 f47Var, int i3) {
                                        f47Var.i(i3, hla.this, b0, b02, g47Var.c);
                                    }
                                });
                            }
                            try {
                                i57Var.h.l.i(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    i57Var.r();
                    return;
                }
            default:
                i57Var.r();
                return;
        }
    }
}

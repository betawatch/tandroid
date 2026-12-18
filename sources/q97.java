// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w97 b;

    public /* synthetic */ q97(w97 w97Var, byte b) {
        this.a = b;
        this.b = w97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                w97Var.getClass();
                return;
            case 1:
                synchronized (w97Var.a) {
                    if (w97Var.v) {
                        return;
                    }
                    final ira R0 = w97Var.t.R0();
                    if (!w97Var.c.hasMessages(1)) {
                        ira iraVar = w97Var.s.c;
                        qv8 qv8Var = R0.a;
                        int i = qv8Var.b;
                        qv8 qv8Var2 = iraVar.a;
                        if (i == qv8Var2.b && qv8Var.e == qv8Var2.e && qv8Var.h == qv8Var2.h && qv8Var.i == qv8Var2.i) {
                            p97 p97Var = w97Var.g.b;
                            uz5 P = p97Var.P();
                            for (int i2 = 0; i2 < P.size(); i2++) {
                                final v87 v87Var = (v87) P.get(i2);
                                p97Var.H0();
                                final boolean d0 = p97Var.d0(v87Var, 16);
                                final boolean d02 = p97Var.d0(v87Var, 17);
                                w97Var.c(v87Var, new v97() { // from class: r97
                                    @Override // v97
                                    public final void f(u87 u87Var, int i3) {
                                        u87Var.j(i3, ira.this, d0, d02, v87Var.c);
                                    }
                                });
                            }
                            try {
                                w97Var.h.l.j(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    w97Var.r();
                    return;
                }
            default:
                w97Var.r();
                return;
        }
    }
}

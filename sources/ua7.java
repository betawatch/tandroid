// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ua7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab7 b;

    public /* synthetic */ ua7(ab7 ab7Var, byte b) {
        this.a = b;
        this.b = ab7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                ab7Var.getClass();
                return;
            case 1:
                synchronized (ab7Var.a) {
                    if (ab7Var.v) {
                        return;
                    }
                    final rsa R0 = ab7Var.t.R0();
                    if (!ab7Var.c.hasMessages(1)) {
                        rsa rsaVar = ab7Var.s.c;
                        yw8 yw8Var = R0.a;
                        int i = yw8Var.b;
                        yw8 yw8Var2 = rsaVar.a;
                        if (i == yw8Var2.b && yw8Var.e == yw8Var2.e && yw8Var.h == yw8Var2.h && yw8Var.i == yw8Var2.i) {
                            ta7 ta7Var = ab7Var.g.b;
                            t06 K = ta7Var.K();
                            for (int i2 = 0; i2 < K.size(); i2++) {
                                final z97 z97Var = (z97) K.get(i2);
                                ta7Var.L0();
                                final boolean c0 = ta7Var.c0(z97Var, 16);
                                final boolean c02 = ta7Var.c0(z97Var, 17);
                                ab7Var.c(z97Var, new za7() { // from class: va7
                                    @Override // za7
                                    public final void d(y97 y97Var, int i3) {
                                        y97Var.j(i3, rsa.this, c0, c02, z97Var.c);
                                    }
                                });
                            }
                            try {
                                ab7Var.h.l.j(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    ab7Var.r();
                    return;
                }
            default:
                ab7Var.r();
                return;
        }
    }
}

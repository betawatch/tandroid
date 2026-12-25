// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class na7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta7 b;

    public /* synthetic */ na7(ta7 ta7Var, byte b) {
        this.a = b;
        this.b = ta7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                ta7Var.getClass();
                return;
            case 1:
                synchronized (ta7Var.a) {
                    if (ta7Var.v) {
                        return;
                    }
                    final zra R0 = ta7Var.t.R0();
                    if (!ta7Var.c.hasMessages(1)) {
                        zra zraVar = ta7Var.s.c;
                        dw8 dw8Var = R0.a;
                        int i = dw8Var.b;
                        dw8 dw8Var2 = zraVar.a;
                        if (i == dw8Var2.b && dw8Var.e == dw8Var2.e && dw8Var.h == dw8Var2.h && dw8Var.i == dw8Var2.i) {
                            ma7 ma7Var = ta7Var.g.b;
                            x06 P = ma7Var.P();
                            for (int i2 = 0; i2 < P.size(); i2++) {
                                final s97 s97Var = (s97) P.get(i2);
                                ma7Var.J0();
                                final boolean e0 = ma7Var.e0(s97Var, 16);
                                final boolean e02 = ma7Var.e0(s97Var, 17);
                                ta7Var.c(s97Var, new sa7() { // from class: oa7
                                    @Override // sa7
                                    public final void e(r97 r97Var, int i3) {
                                        r97Var.j(i3, zra.this, e0, e02, s97Var.c);
                                    }
                                });
                            }
                            try {
                                ta7Var.h.l.j(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    ta7Var.r();
                    return;
                }
            default:
                ta7Var.r();
                return;
        }
    }
}

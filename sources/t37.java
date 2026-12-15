// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class t37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a47 b;

    public /* synthetic */ t37(a47 a47Var, byte b) {
        this.a = b;
        this.b = a47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a47 a47Var = this.b;
        switch (b) {
            case 0:
                a47Var.getClass();
                return;
            case 1:
                synchronized (a47Var.a) {
                    if (a47Var.v) {
                        return;
                    }
                    final fja R0 = a47Var.t.R0();
                    if (!a47Var.c.hasMessages(1)) {
                        fja fjaVar = a47Var.s.c;
                        to8 to8Var = R0.a;
                        int i = to8Var.b;
                        to8 to8Var2 = fjaVar.a;
                        if (i == to8Var2.b && to8Var.e == to8Var2.e && to8Var.h == to8Var2.h && to8Var.i == to8Var2.i) {
                            s37 s37Var = a47Var.g.b;
                            wu5 L = s37Var.L();
                            for (int i2 = 0; i2 < L.size(); i2++) {
                                final x27 x27Var = (x27) L.get(i2);
                                s37Var.y0();
                                final boolean Z = s37Var.Z(x27Var, 16);
                                final boolean Z2 = s37Var.Z(x27Var, 17);
                                a47Var.c(x27Var, new z37() { // from class: v37
                                    @Override // z37
                                    public final void d(w27 w27Var, int i3) {
                                        w27Var.i(i3, fja.this, Z, Z2, x27Var.c);
                                    }
                                });
                            }
                            try {
                                a47Var.h.l.i(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    a47Var.r();
                    return;
                }
            default:
                a47Var.r();
                return;
        }
    }
}

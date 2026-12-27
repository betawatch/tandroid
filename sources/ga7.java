// default package

import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ga7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ma7 b;

    public /* synthetic */ ga7(ma7 ma7Var, byte b) {
        this.a = b;
        this.b = ma7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ma7 ma7Var = this.b;
        switch (b) {
            case 0:
                ma7Var.getClass();
                return;
            case 1:
                synchronized (ma7Var.a) {
                    if (ma7Var.v) {
                        return;
                    }
                    final sra R0 = ma7Var.t.R0();
                    if (!ma7Var.c.hasMessages(1)) {
                        sra sraVar = ma7Var.s.c;
                        yv8 yv8Var = R0.a;
                        int i = yv8Var.b;
                        yv8 yv8Var2 = sraVar.a;
                        if (i == yv8Var2.b && yv8Var.e == yv8Var2.e && yv8Var.h == yv8Var2.h && yv8Var.i == yv8Var2.i) {
                            fa7 fa7Var = ma7Var.g.b;
                            r06 K = fa7Var.K();
                            for (int i2 = 0; i2 < K.size(); i2++) {
                                final l97 l97Var = (l97) K.get(i2);
                                fa7Var.L0();
                                final boolean c0 = fa7Var.c0(l97Var, 16);
                                final boolean c02 = fa7Var.c0(l97Var, 17);
                                ma7Var.c(l97Var, new la7() { // from class: ha7
                                    @Override // la7
                                    public final void d(k97 k97Var, int i3) {
                                        k97Var.j(i3, sra.this, c0, c02, l97Var.c);
                                    }
                                });
                            }
                            try {
                                ma7Var.h.l.j(0, R0, true, true, 0);
                            } catch (RemoteException e) {
                                flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    ma7Var.r();
                    return;
                }
            default:
                ma7Var.r();
                return;
        }
    }
}

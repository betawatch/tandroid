// default package

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ot9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut9 b;

    public /* synthetic */ ot9(ut9 ut9Var, byte b) {
        this.a = b;
        this.b = ut9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut9 ut9Var = this.b;
        switch (b) {
            case 0:
                jv9 jv9Var = ut9Var.V;
                if (jv9Var != null && ut9Var.X) {
                    ut9Var.X = false;
                    yz0 yz0Var = jv9Var.e;
                    Objects.requireNonNull(yz0Var);
                    jv9Var.b.post(new hz0(yz0Var, (byte) 7));
                    break;
                } else if (!ut9Var.w && ut9Var.P != null && jv9Var == null) {
                    ut9Var.V = new jv9(ut9Var.e, ut9Var.f, ut9Var.k(), new tt9(ut9Var));
                    kv9 kv9Var = new kv9();
                    ut9Var.W = kv9Var;
                    rt9 rt9Var = ut9Var.Q;
                    if (rt9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = kv9Var.a;
                        if (!copyOnWriteArrayList.contains(rt9Var)) {
                            copyOnWriteArrayList.add(rt9Var);
                        }
                    }
                    ut9Var.V.l(ut9Var.W, null);
                    jv9 jv9Var2 = ut9Var.V;
                    float f = ut9Var.H;
                    jv9Var2.getClass();
                    jv9Var2.b.post(new ht(jv9Var2, f, (byte) 5));
                    ut9Var.V.k(a.o());
                    jv9 jv9Var3 = ut9Var.V;
                    jv9Var3.getClass();
                    jv9Var3.b.post(new yt9(jv9Var3, (byte) 3));
                    break;
                }
                break;
            case 1:
                ut9Var.C(true);
                break;
            default:
                ut9Var.C(true);
                break;
        }
    }
}

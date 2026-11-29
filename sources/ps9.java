// default package

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ps9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs9 b;

    public /* synthetic */ ps9(vs9 vs9Var, byte b) {
        this.a = b;
        this.b = vs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vs9 vs9Var = this.b;
        switch (b) {
            case 0:
                ku9 ku9Var = vs9Var.V;
                if (ku9Var != null && vs9Var.X) {
                    vs9Var.X = false;
                    x01 x01Var = ku9Var.e;
                    Objects.requireNonNull(x01Var);
                    ku9Var.b.post(new g01(x01Var, (byte) 7));
                    break;
                } else if (!vs9Var.w && vs9Var.P != null && ku9Var == null) {
                    vs9Var.V = new ku9(vs9Var.e, vs9Var.f, vs9Var.k(), new us9(vs9Var));
                    lu9 lu9Var = new lu9();
                    vs9Var.W = lu9Var;
                    ss9 ss9Var = vs9Var.Q;
                    if (ss9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = lu9Var.a;
                        if (!copyOnWriteArrayList.contains(ss9Var)) {
                            copyOnWriteArrayList.add(ss9Var);
                        }
                    }
                    vs9Var.V.l(vs9Var.W, null);
                    ku9 ku9Var2 = vs9Var.V;
                    float f = vs9Var.H;
                    ku9Var2.getClass();
                    ku9Var2.b.post(new iu(ku9Var2, f, (byte) 5));
                    vs9Var.V.k(a.o());
                    ku9 ku9Var3 = vs9Var.V;
                    ku9Var3.getClass();
                    ku9Var3.b.post(new zs9(ku9Var3, (byte) 3));
                    break;
                }
                break;
            case 1:
                vs9Var.C(true);
                break;
            default:
                vs9Var.C(true);
                break;
        }
    }
}

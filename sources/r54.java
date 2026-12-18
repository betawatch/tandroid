// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r54 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c84 b;

    public /* synthetic */ r54(c84 c84Var, byte b) {
        this.a = b;
        this.b = c84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c84 c84Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if (!c84Var.a()) {
                    c84Var.x.U.K0.d(true);
                    Utilities.B(new r54(c84Var, (byte) 1), new b84(c84Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = c84Var.r;
                ArrayList arrayList2 = c84Var.h;
                d84 d84Var = c84Var.x;
                i84 i84Var = d84Var.U;
                if (d84Var.Q == c84Var.b) {
                    arrayList2.remove(arrayList);
                    d84Var.I = c84Var.c;
                    d84Var.J = c84Var.d;
                    d84Var.K = c84Var.e;
                    d84Var.L = c84Var.f;
                    d84Var.M = arrayList2;
                    d84Var.N = c84Var.n;
                    d84Var.O = new ArrayList(arrayList);
                    i84Var.K0.d(false);
                    gn9 adapter = i84Var.H0.getAdapter();
                    d84 d84Var2 = i84Var.D0;
                    if (adapter != d84Var2) {
                        i84Var.H0.setAdapter(d84Var2);
                    }
                    d84Var.f();
                    break;
                }
                break;
        }
    }
}

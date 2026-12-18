// default package

import android.util.Pair;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc7 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ bc7(cc7 cc7Var, Pair pair, byte b) {
        this.a = b;
        this.b = cc7Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        cc7 cc7Var = this.b;
        switch (b) {
            case 0:
                cc7Var.b.i.J(((Integer) pair.first).intValue(), (sb7) pair.second);
                break;
            default:
                cc7Var.b.i.z(((Integer) pair.first).intValue(), (sb7) pair.second);
                break;
        }
    }
}

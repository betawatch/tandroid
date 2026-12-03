// default package

import android.util.Pair;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class a47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ hx6 d;

    public /* synthetic */ a47(d47 d47Var, Pair pair, hx6 hx6Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = pair;
        this.d = hx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hx6 hx6Var = this.d;
        Pair pair = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                ec3 ec3Var = d47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                t37 t37Var = (t37) pair.second;
                t37Var.getClass();
                ec3Var.k(intValue, t37Var, hx6Var);
                break;
            default:
                d47Var.b.i.j(((Integer) pair.first).intValue(), (t37) pair.second, hx6Var);
                break;
        }
    }
}

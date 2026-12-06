// default package

import android.util.Pair;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class q47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ xx6 d;

    public /* synthetic */ q47(t47 t47Var, Pair pair, xx6 xx6Var, byte b) {
        this.a = b;
        this.b = t47Var;
        this.c = pair;
        this.d = xx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx6 xx6Var = this.d;
        Pair pair = this.c;
        t47 t47Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = t47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                j47 j47Var = (j47) pair.second;
                j47Var.getClass();
                ic3Var.k(intValue, j47Var, xx6Var);
                break;
            default:
                t47Var.b.i.j(((Integer) pair.first).intValue(), (j47) pair.second, xx6Var);
                break;
        }
    }
}

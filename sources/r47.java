// default package

import android.util.Pair;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class r47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ze6 d;
    public final /* synthetic */ xx6 e;

    public /* synthetic */ r47(t47 t47Var, Pair pair, ze6 ze6Var, xx6 xx6Var, byte b) {
        this.a = b;
        this.b = t47Var;
        this.c = pair;
        this.d = ze6Var;
        this.e = xx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx6 xx6Var = this.e;
        ze6 ze6Var = this.d;
        Pair pair = this.c;
        t47 t47Var = this.b;
        switch (b) {
            case 0:
                t47Var.b.i.s(((Integer) pair.first).intValue(), (j47) pair.second, ze6Var, xx6Var);
                break;
            default:
                t47Var.b.i.u(((Integer) pair.first).intValue(), (j47) pair.second, ze6Var, xx6Var);
                break;
        }
    }
}

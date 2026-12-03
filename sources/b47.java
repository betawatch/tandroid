// default package

import android.util.Pair;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class b47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ke6 d;
    public final /* synthetic */ hx6 e;

    public /* synthetic */ b47(d47 d47Var, Pair pair, ke6 ke6Var, hx6 hx6Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = pair;
        this.d = ke6Var;
        this.e = hx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hx6 hx6Var = this.e;
        ke6 ke6Var = this.d;
        Pair pair = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                d47Var.b.i.s(((Integer) pair.first).intValue(), (t37) pair.second, ke6Var, hx6Var);
                break;
            default:
                d47Var.b.i.u(((Integer) pair.first).intValue(), (t37) pair.second, ke6Var, hx6Var);
                break;
        }
    }
}

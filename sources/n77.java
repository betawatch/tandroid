// default package

import android.util.Pair;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class n77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p77 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ qh6 d;
    public final /* synthetic */ t07 e;

    public /* synthetic */ n77(p77 p77Var, Pair pair, qh6 qh6Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = pair;
        this.d = qh6Var;
        this.e = t07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t07 t07Var = this.e;
        qh6 qh6Var = this.d;
        Pair pair = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                p77Var.b.i.s(((Integer) pair.first).intValue(), (f77) pair.second, qh6Var, t07Var);
                break;
            default:
                p77Var.b.i.u(((Integer) pair.first).intValue(), (f77) pair.second, qh6Var, t07Var);
                break;
        }
    }
}

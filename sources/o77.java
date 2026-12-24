// default package

import android.util.Pair;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class o77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p77 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ o77(p77 p77Var, Pair pair, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                p77Var.b.i.I(((Integer) pair.first).intValue(), (f77) pair.second);
                break;
            default:
                p77Var.b.i.y(((Integer) pair.first).intValue(), (f77) pair.second);
                break;
        }
    }
}

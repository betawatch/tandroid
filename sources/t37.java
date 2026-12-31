// default package

import android.util.Pair;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class t37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u37 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ t37(u37 u37Var, Pair pair, byte b) {
        this.a = b;
        this.b = u37Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        u37 u37Var = this.b;
        switch (b) {
            case 0:
                u37Var.b.i.J(((Integer) pair.first).intValue(), (k37) pair.second);
                break;
            default:
                u37Var.b.i.y(((Integer) pair.first).intValue(), (k37) pair.second);
                break;
        }
    }
}

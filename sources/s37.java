// default package

import android.util.Pair;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class s37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u37 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ud6 d;
    public final /* synthetic */ ax6 e;

    public /* synthetic */ s37(u37 u37Var, Pair pair, ud6 ud6Var, ax6 ax6Var, byte b) {
        this.a = b;
        this.b = u37Var;
        this.c = pair;
        this.d = ud6Var;
        this.e = ax6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax6 ax6Var = this.e;
        ud6 ud6Var = this.d;
        Pair pair = this.c;
        u37 u37Var = this.b;
        switch (b) {
            case 0:
                u37Var.b.i.s(((Integer) pair.first).intValue(), (k37) pair.second, ud6Var, ax6Var);
                break;
            default:
                u37Var.b.i.u(((Integer) pair.first).intValue(), (k37) pair.second, ud6Var, ax6Var);
                break;
        }
    }
}

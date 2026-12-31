// default package

import android.util.Pair;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class r37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u37 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ax6 d;

    public /* synthetic */ r37(u37 u37Var, Pair pair, ax6 ax6Var, byte b) {
        this.a = b;
        this.b = u37Var;
        this.c = pair;
        this.d = ax6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax6 ax6Var = this.d;
        Pair pair = this.c;
        u37 u37Var = this.b;
        switch (b) {
            case 0:
                ua3 ua3Var = u37Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                k37 k37Var = (k37) pair.second;
                k37Var.getClass();
                ua3Var.c(intValue, k37Var, ax6Var);
                break;
            default:
                u37Var.b.i.b(((Integer) pair.first).intValue(), (k37) pair.second, ax6Var);
                break;
        }
    }
}

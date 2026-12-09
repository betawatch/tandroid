// default package

import android.util.Pair;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class u57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x57 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ cz6 d;

    public /* synthetic */ u57(x57 x57Var, Pair pair, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = pair;
        this.d = cz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz6 cz6Var = this.d;
        Pair pair = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                nc3 nc3Var = x57Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                n57 n57Var = (n57) pair.second;
                n57Var.getClass();
                nc3Var.k(intValue, n57Var, cz6Var);
                break;
            default:
                x57Var.b.i.j(((Integer) pair.first).intValue(), (n57) pair.second, cz6Var);
                break;
        }
    }
}

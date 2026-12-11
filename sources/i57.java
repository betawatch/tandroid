// default package

import android.util.Pair;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class i57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l57 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ qy6 d;

    public /* synthetic */ i57(l57 l57Var, Pair pair, qy6 qy6Var, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = pair;
        this.d = qy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy6 qy6Var = this.d;
        Pair pair = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                lc3 lc3Var = l57Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                b57 b57Var = (b57) pair.second;
                b57Var.getClass();
                lc3Var.k(intValue, b57Var, qy6Var);
                break;
            default:
                l57Var.b.i.j(((Integer) pair.first).intValue(), (b57) pair.second, qy6Var);
                break;
        }
    }
}

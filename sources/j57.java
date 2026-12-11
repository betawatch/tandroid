// default package

import android.util.Pair;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class j57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l57 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ dg6 d;
    public final /* synthetic */ qy6 e;

    public /* synthetic */ j57(l57 l57Var, Pair pair, dg6 dg6Var, qy6 qy6Var, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = pair;
        this.d = dg6Var;
        this.e = qy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy6 qy6Var = this.e;
        dg6 dg6Var = this.d;
        Pair pair = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                l57Var.b.i.s(((Integer) pair.first).intValue(), (b57) pair.second, dg6Var, qy6Var);
                break;
            default:
                l57Var.b.i.u(((Integer) pair.first).intValue(), (b57) pair.second, dg6Var, qy6Var);
                break;
        }
    }
}

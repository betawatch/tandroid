// default package

import android.util.Pair;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class g37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i37 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ od6 d;
    public final /* synthetic */ mw6 e;

    public /* synthetic */ g37(i37 i37Var, Pair pair, od6 od6Var, mw6 mw6Var, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = pair;
        this.d = od6Var;
        this.e = mw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mw6 mw6Var = this.e;
        od6 od6Var = this.d;
        Pair pair = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                i37Var.b.i.s(((Integer) pair.first).intValue(), (y27) pair.second, od6Var, mw6Var);
                break;
            default:
                i37Var.b.i.u(((Integer) pair.first).intValue(), (y27) pair.second, od6Var, mw6Var);
                break;
        }
    }
}

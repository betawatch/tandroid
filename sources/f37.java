// default package

import android.util.Pair;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class f37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i37 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ mw6 d;

    public /* synthetic */ f37(i37 i37Var, Pair pair, mw6 mw6Var, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = pair;
        this.d = mw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mw6 mw6Var = this.d;
        Pair pair = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                kb3 kb3Var = i37Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                y27 y27Var = (y27) pair.second;
                y27Var.getClass();
                kb3Var.k(intValue, y27Var, mw6Var);
                break;
            default:
                i37Var.b.i.j(((Integer) pair.first).intValue(), (y27) pair.second, mw6Var);
                break;
        }
    }
}

// default package

import android.util.Pair;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class e67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ zg6 d;
    public final /* synthetic */ lz6 e;

    public /* synthetic */ e67(g67 g67Var, Pair pair, zg6 zg6Var, lz6 lz6Var, byte b) {
        this.a = b;
        this.b = g67Var;
        this.c = pair;
        this.d = zg6Var;
        this.e = lz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lz6 lz6Var = this.e;
        zg6 zg6Var = this.d;
        Pair pair = this.c;
        g67 g67Var = this.b;
        switch (b) {
            case 0:
                g67Var.b.i.s(((Integer) pair.first).intValue(), (w57) pair.second, zg6Var, lz6Var);
                break;
            default:
                g67Var.b.i.u(((Integer) pair.first).intValue(), (w57) pair.second, zg6Var, lz6Var);
                break;
        }
    }
}

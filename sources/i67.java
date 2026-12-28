// default package

import android.util.Pair;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class i67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ eh6 d;
    public final /* synthetic */ rz6 e;

    public /* synthetic */ i67(k67 k67Var, Pair pair, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = eh6Var;
        this.e = rz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz6 rz6Var = this.e;
        eh6 eh6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                k67Var.b.i.s(((Integer) pair.first).intValue(), (a67) pair.second, eh6Var, rz6Var);
                break;
            default:
                k67Var.b.i.u(((Integer) pair.first).intValue(), (a67) pair.second, eh6Var, rz6Var);
                break;
        }
    }
}

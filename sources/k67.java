// default package

import android.util.Pair;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class k67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ eh6 d;
    public final /* synthetic */ rz6 e;

    public /* synthetic */ k67(m67 m67Var, Pair pair, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = m67Var;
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
        m67 m67Var = this.b;
        switch (b) {
            case 0:
                m67Var.b.i.s(((Integer) pair.first).intValue(), (c67) pair.second, eh6Var, rz6Var);
                break;
            default:
                m67Var.b.i.u(((Integer) pair.first).intValue(), (c67) pair.second, eh6Var, rz6Var);
                break;
        }
    }
}

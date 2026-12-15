// default package

import android.util.Pair;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class j67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ rz6 d;

    public /* synthetic */ j67(m67 m67Var, Pair pair, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = m67Var;
        this.c = pair;
        this.d = rz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz6 rz6Var = this.d;
        Pair pair = this.c;
        m67 m67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = m67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                c67 c67Var = (c67) pair.second;
                c67Var.getClass();
                zc3Var.k(intValue, c67Var, rz6Var);
                break;
            default:
                m67Var.b.i.i(((Integer) pair.first).intValue(), (c67) pair.second, rz6Var);
                break;
        }
    }
}

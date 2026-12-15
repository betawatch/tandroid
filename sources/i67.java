// default package

import android.util.Pair;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ch6 d;
    public final /* synthetic */ pz6 e;

    public /* synthetic */ i67(k67 k67Var, Pair pair, ch6 ch6Var, pz6 pz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = ch6Var;
        this.e = pz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz6 pz6Var = this.e;
        ch6 ch6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                k67Var.b.i.s(((Integer) pair.first).intValue(), (a67) pair.second, ch6Var, pz6Var);
                break;
            default:
                k67Var.b.i.u(((Integer) pair.first).intValue(), (a67) pair.second, ch6Var, pz6Var);
                break;
        }
    }
}

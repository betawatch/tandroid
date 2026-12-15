// default package

import android.util.Pair;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ pz6 d;

    public /* synthetic */ h67(k67 k67Var, Pair pair, pz6 pz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = pz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz6 pz6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = k67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                a67 a67Var = (a67) pair.second;
                a67Var.getClass();
                zc3Var.k(intValue, a67Var, pz6Var);
                break;
            default:
                k67Var.b.i.i(((Integer) pair.first).intValue(), (a67) pair.second, pz6Var);
                break;
        }
    }
}

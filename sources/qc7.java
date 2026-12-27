// default package

import android.util.Pair;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ b67 d;

    public /* synthetic */ qc7(tc7 tc7Var, Pair pair, b67 b67Var, byte b) {
        this.a = b;
        this.b = tc7Var;
        this.c = pair;
        this.d = b67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b67 b67Var = this.d;
        Pair pair = this.c;
        tc7 tc7Var = this.b;
        switch (b) {
            case 0:
                ef3 ef3Var = tc7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                jc7 jc7Var = (jc7) pair.second;
                jc7Var.getClass();
                ef3Var.j(intValue, jc7Var, b67Var);
                break;
            default:
                tc7Var.b.i.i(((Integer) pair.first).intValue(), (jc7) pair.second, b67Var);
                break;
        }
    }
}

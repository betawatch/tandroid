// default package

import android.util.Pair;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ed7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ p67 d;

    public /* synthetic */ ed7(hd7 hd7Var, Pair pair, p67 p67Var, byte b) {
        this.a = b;
        this.b = hd7Var;
        this.c = pair;
        this.d = p67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p67 p67Var = this.d;
        Pair pair = this.c;
        hd7 hd7Var = this.b;
        switch (b) {
            case 0:
                ff3 ff3Var = hd7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                xc7 xc7Var = (xc7) pair.second;
                xc7Var.getClass();
                ff3Var.j(intValue, xc7Var, p67Var);
                break;
            default:
                hd7Var.b.i.i(((Integer) pair.first).intValue(), (xc7) pair.second, p67Var);
                break;
        }
    }
}

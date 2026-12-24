// default package

import android.util.Pair;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class md7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ w67 d;

    public /* synthetic */ md7(pd7 pd7Var, Pair pair, w67 w67Var, byte b) {
        this.a = b;
        this.b = pd7Var;
        this.c = pair;
        this.d = w67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w67 w67Var = this.d;
        Pair pair = this.c;
        pd7 pd7Var = this.b;
        switch (b) {
            case 0:
                nf3 nf3Var = pd7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                fd7 fd7Var = (fd7) pair.second;
                fd7Var.getClass();
                nf3Var.k(intValue, fd7Var, w67Var);
                break;
            default:
                pd7Var.b.i.i(((Integer) pair.first).intValue(), (fd7) pair.second, w67Var);
                break;
        }
    }
}

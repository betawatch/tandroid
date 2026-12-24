// default package

import android.util.Pair;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ rn6 d;
    public final /* synthetic */ w67 e;

    public /* synthetic */ nd7(pd7 pd7Var, Pair pair, rn6 rn6Var, w67 w67Var, byte b) {
        this.a = b;
        this.b = pd7Var;
        this.c = pair;
        this.d = rn6Var;
        this.e = w67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w67 w67Var = this.e;
        rn6 rn6Var = this.d;
        Pair pair = this.c;
        pd7 pd7Var = this.b;
        switch (b) {
            case 0:
                pd7Var.b.i.t(((Integer) pair.first).intValue(), (fd7) pair.second, rn6Var, w67Var);
                break;
            default:
                pd7Var.b.i.v(((Integer) pair.first).intValue(), (fd7) pair.second, rn6Var, w67Var);
                break;
        }
    }
}

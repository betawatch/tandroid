// default package

import android.util.Pair;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class od7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd7 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ od7(pd7 pd7Var, Pair pair, byte b) {
        this.a = b;
        this.b = pd7Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        pd7 pd7Var = this.b;
        switch (b) {
            case 0:
                pd7Var.b.i.J(((Integer) pair.first).intValue(), (fd7) pair.second);
                break;
            default:
                pd7Var.b.i.z(((Integer) pair.first).intValue(), (fd7) pair.second);
                break;
        }
    }
}

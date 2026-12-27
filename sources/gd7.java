// default package

import android.util.Pair;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class gd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd7 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ gd7(hd7 hd7Var, Pair pair, byte b) {
        this.a = b;
        this.b = hd7Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        hd7 hd7Var = this.b;
        switch (b) {
            case 0:
                hd7Var.b.i.J(((Integer) pair.first).intValue(), (xc7) pair.second);
                break;
            default:
                hd7Var.b.i.z(((Integer) pair.first).intValue(), (xc7) pair.second);
                break;
        }
    }
}

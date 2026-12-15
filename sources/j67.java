// default package

import android.util.Pair;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k67 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ j67(k67 k67Var, Pair pair, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                k67Var.b.i.I(((Integer) pair.first).intValue(), (a67) pair.second);
                break;
            default:
                k67Var.b.i.y(((Integer) pair.first).intValue(), (a67) pair.second);
                break;
        }
    }
}

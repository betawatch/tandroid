// default package

import android.util.Pair;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                k67Var.b.i.J(((Integer) pair.first).intValue(), (a67) pair.second);
                break;
            default:
                k67Var.b.i.z(((Integer) pair.first).intValue(), (a67) pair.second);
                break;
        }
    }
}

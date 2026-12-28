// default package

import android.util.Pair;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class h67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ rz6 d;

    public /* synthetic */ h67(k67 k67Var, Pair pair, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = rz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz6 rz6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = k67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                a67 a67Var = (a67) pair.second;
                a67Var.getClass();
                ic3Var.d(intValue, a67Var, rz6Var);
                break;
            default:
                k67Var.b.i.b(((Integer) pair.first).intValue(), (a67) pair.second, rz6Var);
                break;
        }
    }
}

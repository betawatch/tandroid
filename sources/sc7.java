// default package

import android.util.Pair;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc7 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ sc7(tc7 tc7Var, Pair pair, byte b) {
        this.a = b;
        this.b = tc7Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        tc7 tc7Var = this.b;
        switch (b) {
            case 0:
                tc7Var.b.i.J(((Integer) pair.first).intValue(), (jc7) pair.second);
                break;
            default:
                tc7Var.b.i.z(((Integer) pair.first).intValue(), (jc7) pair.second);
                break;
        }
    }
}

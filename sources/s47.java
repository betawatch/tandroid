// default package

import android.util.Pair;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class s47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t47 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ s47(t47 t47Var, Pair pair, byte b) {
        this.a = b;
        this.b = t47Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        t47 t47Var = this.b;
        switch (b) {
            case 0:
                t47Var.b.i.I(((Integer) pair.first).intValue(), (j47) pair.second);
                break;
            default:
                t47Var.b.i.y(((Integer) pair.first).intValue(), (j47) pair.second);
                break;
        }
    }
}

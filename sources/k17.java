// default package

import android.util.Pair;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m17 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ sb6 d;
    public final /* synthetic */ tu6 e;

    public /* synthetic */ k17(m17 m17Var, Pair pair, sb6 sb6Var, tu6 tu6Var, byte b) {
        this.a = b;
        this.b = m17Var;
        this.c = pair;
        this.d = sb6Var;
        this.e = tu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu6 tu6Var = this.e;
        sb6 sb6Var = this.d;
        Pair pair = this.c;
        m17 m17Var = this.b;
        switch (b) {
            case 0:
                m17Var.b.i.f(((Integer) pair.first).intValue(), (c17) pair.second, sb6Var, tu6Var);
                break;
            default:
                m17Var.b.i.u(((Integer) pair.first).intValue(), (c17) pair.second, sb6Var, tu6Var);
                break;
        }
    }
}

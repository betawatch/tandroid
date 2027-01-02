// default package

import android.util.Pair;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m17 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ tu6 d;

    public /* synthetic */ j17(m17 m17Var, Pair pair, tu6 tu6Var, byte b) {
        this.a = b;
        this.b = m17Var;
        this.c = pair;
        this.d = tu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu6 tu6Var = this.d;
        Pair pair = this.c;
        m17 m17Var = this.b;
        switch (b) {
            case 0:
                p93 p93Var = m17Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                c17 c17Var = (c17) pair.second;
                c17Var.getClass();
                p93Var.c(intValue, c17Var, tu6Var);
                break;
            default:
                m17Var.b.i.b(((Integer) pair.first).intValue(), (c17) pair.second, tu6Var);
                break;
        }
    }
}

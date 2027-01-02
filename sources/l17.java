// default package

import android.util.Pair;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class l17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m17 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ l17(m17 m17Var, Pair pair, byte b) {
        this.a = b;
        this.b = m17Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        m17 m17Var = this.b;
        switch (b) {
            case 0:
                m17Var.b.i.J(((Integer) pair.first).intValue(), (c17) pair.second);
                break;
            default:
                m17Var.b.i.y(((Integer) pair.first).intValue(), (c17) pair.second);
                break;
        }
    }
}

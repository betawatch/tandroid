// default package

import android.util.Pair;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class h37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i37 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ h37(i37 i37Var, Pair pair, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                i37Var.b.i.I(((Integer) pair.first).intValue(), (y27) pair.second);
                break;
            default:
                i37Var.b.i.y(((Integer) pair.first).intValue(), (y27) pair.second);
                break;
        }
    }
}

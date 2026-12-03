// default package

import android.util.Pair;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class b47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c47 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ b47(c47 c47Var, Pair pair, byte b) {
        this.a = b;
        this.b = c47Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        c47 c47Var = this.b;
        switch (b) {
            case 0:
                c47Var.b.i.I(((Integer) pair.first).intValue(), (s37) pair.second);
                break;
            default:
                c47Var.b.i.y(((Integer) pair.first).intValue(), (s37) pair.second);
                break;
        }
    }
}

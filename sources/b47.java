// default package

import android.util.Pair;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

// default package

import android.util.Pair;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class a47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ je6 d;
    public final /* synthetic */ gx6 e;

    public /* synthetic */ a47(c47 c47Var, Pair pair, je6 je6Var, gx6 gx6Var, byte b) {
        this.a = b;
        this.b = c47Var;
        this.c = pair;
        this.d = je6Var;
        this.e = gx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gx6 gx6Var = this.e;
        je6 je6Var = this.d;
        Pair pair = this.c;
        c47 c47Var = this.b;
        switch (b) {
            case 0:
                c47Var.b.i.s(((Integer) pair.first).intValue(), (s37) pair.second, je6Var, gx6Var);
                break;
            default:
                c47Var.b.i.u(((Integer) pair.first).intValue(), (s37) pair.second, je6Var, gx6Var);
                break;
        }
    }
}

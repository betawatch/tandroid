// default package

import android.util.Pair;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class m77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p77 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ t07 d;

    public /* synthetic */ m77(p77 p77Var, Pair pair, t07 t07Var, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = pair;
        this.d = t07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t07 t07Var = this.d;
        Pair pair = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                uc3 uc3Var = p77Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                f77 f77Var = (f77) pair.second;
                f77Var.getClass();
                uc3Var.k(intValue, f77Var, t07Var);
                break;
            default:
                p77Var.b.i.j(((Integer) pair.first).intValue(), (f77) pair.second, t07Var);
                break;
        }
    }
}

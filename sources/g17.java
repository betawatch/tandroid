// default package

import android.util.Pair;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class g17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j17 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ nu6 d;

    public /* synthetic */ g17(j17 j17Var, Pair pair, nu6 nu6Var, byte b) {
        this.a = b;
        this.b = j17Var;
        this.c = pair;
        this.d = nu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu6 nu6Var = this.d;
        Pair pair = this.c;
        j17 j17Var = this.b;
        switch (b) {
            case 0:
                na3 na3Var = j17Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                z07 z07Var = (z07) pair.second;
                z07Var.getClass();
                na3Var.k(intValue, z07Var, nu6Var);
                break;
            default:
                j17Var.b.i.j(((Integer) pair.first).intValue(), (z07) pair.second, nu6Var);
                break;
        }
    }
}

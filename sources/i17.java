// default package

import android.util.Pair;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class i17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j17 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ i17(j17 j17Var, Pair pair, byte b) {
        this.a = b;
        this.b = j17Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        j17 j17Var = this.b;
        switch (b) {
            case 0:
                j17Var.b.i.I(((Integer) pair.first).intValue(), (z07) pair.second);
                break;
            default:
                j17Var.b.i.y(((Integer) pair.first).intValue(), (z07) pair.second);
                break;
        }
    }
}

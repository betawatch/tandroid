// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w64 b;
    public final /* synthetic */ j17 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ e27 e;

    public /* synthetic */ c27(e27 e27Var, w64 w64Var, j17 j17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = e27Var;
        this.b = w64Var;
        this.c = j17Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        j17 j17Var = this.c;
        e27 e27Var = this.e;
        w64 w64Var = this.b;
        switch (b) {
            case 0:
                w64Var.n0(e27Var, j17Var, arrayList);
                break;
            default:
                w64Var.n0(e27Var, j17Var, arrayList);
                break;
        }
    }
}

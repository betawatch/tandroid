// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w64 b;
    public final /* synthetic */ l17 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ g27 e;

    public /* synthetic */ e27(g27 g27Var, w64 w64Var, l17 l17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = g27Var;
        this.b = w64Var;
        this.c = l17Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        l17 l17Var = this.c;
        g27 g27Var = this.e;
        w64 w64Var = this.b;
        switch (b) {
            case 0:
                w64Var.n0(g27Var, l17Var, arrayList);
                break;
            default:
                w64Var.n0(g27Var, l17Var, arrayList);
                break;
        }
    }
}

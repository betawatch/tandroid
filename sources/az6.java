// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class az6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo3 b;
    public final /* synthetic */ hy6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ cz6 e;

    public /* synthetic */ az6(cz6 cz6Var, eo3 eo3Var, hy6 hy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = cz6Var;
        this.b = eo3Var;
        this.c = hy6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        hy6 hy6Var = this.c;
        cz6 cz6Var = this.e;
        eo3 eo3Var = this.b;
        switch (b) {
            case 0:
                eo3Var.N(cz6Var, hy6Var, arrayList);
                break;
            default:
                eo3Var.N(cz6Var, hy6Var, arrayList);
                break;
        }
    }
}

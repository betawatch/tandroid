// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class f07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap3 b;
    public final /* synthetic */ mz6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ h07 e;

    public /* synthetic */ f07(h07 h07Var, ap3 ap3Var, mz6 mz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = h07Var;
        this.b = ap3Var;
        this.c = mz6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        mz6 mz6Var = this.c;
        h07 h07Var = this.e;
        ap3 ap3Var = this.b;
        switch (b) {
            case 0:
                ap3Var.J(h07Var, mz6Var, arrayList);
                break;
            default:
                ap3Var.J(h07Var, mz6Var, arrayList);
                break;
        }
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv4 b;
    public final /* synthetic */ x07 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ s17 e;

    public /* synthetic */ q17(s17 s17Var, cv4 cv4Var, x07 x07Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = s17Var;
        this.b = cv4Var;
        this.c = x07Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        x07 x07Var = this.c;
        s17 s17Var = this.e;
        cv4 cv4Var = this.b;
        switch (b) {
            case 0:
                cv4Var.c0(s17Var, x07Var, arrayList);
                break;
            default:
                cv4Var.c0(s17Var, x07Var, arrayList);
                break;
        }
    }
}

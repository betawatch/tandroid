// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo3 b;
    public final /* synthetic */ az6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ vz6 e;

    public /* synthetic */ tz6(vz6 vz6Var, zo3 zo3Var, az6 az6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = vz6Var;
        this.b = zo3Var;
        this.c = az6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        az6 az6Var = this.c;
        vz6 vz6Var = this.e;
        zo3 zo3Var = this.b;
        switch (b) {
            case 0:
                zo3Var.V(vz6Var, az6Var, arrayList);
                break;
            default:
                zo3Var.V(vz6Var, az6Var, arrayList);
                break;
        }
    }
}

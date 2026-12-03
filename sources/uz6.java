// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class uz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap3 b;
    public final /* synthetic */ bz6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ wz6 e;

    public /* synthetic */ uz6(wz6 wz6Var, ap3 ap3Var, bz6 bz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = wz6Var;
        this.b = ap3Var;
        this.c = bz6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        bz6 bz6Var = this.c;
        wz6 wz6Var = this.e;
        ap3 ap3Var = this.b;
        switch (b) {
            case 0:
                ap3Var.V(wz6Var, bz6Var, arrayList);
                break;
            default:
                ap3Var.V(wz6Var, bz6Var, arrayList);
                break;
        }
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e44 b;
    public final /* synthetic */ iw6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ dx6 e;

    public /* synthetic */ bx6(dx6 dx6Var, e44 e44Var, iw6 iw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = dx6Var;
        this.b = e44Var;
        this.c = iw6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        iw6 iw6Var = this.c;
        dx6 dx6Var = this.e;
        e44 e44Var = this.b;
        switch (b) {
            case 0:
                e44Var.P(dx6Var, iw6Var, arrayList);
                break;
            default:
                e44Var.P(dx6Var, iw6Var, arrayList);
                break;
        }
    }
}

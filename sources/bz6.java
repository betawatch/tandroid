// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo3 b;
    public final /* synthetic */ iy6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ dz6 e;

    public /* synthetic */ bz6(dz6 dz6Var, fo3 fo3Var, iy6 iy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = dz6Var;
        this.b = fo3Var;
        this.c = iy6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        iy6 iy6Var = this.c;
        dz6 dz6Var = this.e;
        fo3 fo3Var = this.b;
        switch (b) {
            case 0:
                fo3Var.N(dz6Var, iy6Var, arrayList);
                break;
            default:
                fo3Var.N(dz6Var, iy6Var, arrayList);
                break;
        }
    }
}

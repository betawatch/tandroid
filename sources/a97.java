// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;
    public final /* synthetic */ h87 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ c97 e;

    public /* synthetic */ a97(c97 c97Var, bl3 bl3Var, h87 h87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = c97Var;
        this.b = bl3Var;
        this.c = h87Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        h87 h87Var = this.c;
        c97 c97Var = this.e;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.D(c97Var, h87Var, arrayList);
                break;
            default:
                bl3Var.D(c97Var, h87Var, arrayList);
                break;
        }
    }
}

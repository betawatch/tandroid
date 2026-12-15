// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v64 b;
    public final /* synthetic */ i17 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ d27 e;

    public /* synthetic */ b27(d27 d27Var, v64 v64Var, i17 i17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = d27Var;
        this.b = v64Var;
        this.c = i17Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        i17 i17Var = this.c;
        d27 d27Var = this.e;
        v64 v64Var = this.b;
        switch (b) {
            case 0:
                v64Var.n0(d27Var, i17Var, arrayList);
                break;
            default:
                v64Var.n0(d27Var, i17Var, arrayList);
                break;
        }
    }
}

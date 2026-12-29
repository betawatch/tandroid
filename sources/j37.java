// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd3 b;
    public final /* synthetic */ q27 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ l37 e;

    public /* synthetic */ j37(l37 l37Var, zd3 zd3Var, q27 q27Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = l37Var;
        this.b = zd3Var;
        this.c = q27Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        q27 q27Var = this.c;
        l37 l37Var = this.e;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.v0(l37Var, q27Var, arrayList);
                break;
            default:
                zd3Var.v0(l37Var, q27Var, arrayList);
                break;
        }
    }
}

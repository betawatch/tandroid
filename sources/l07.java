// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm4 b;
    public final /* synthetic */ sz6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ n07 e;

    public /* synthetic */ l07(n07 n07Var, pm4 pm4Var, sz6 sz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = n07Var;
        this.b = pm4Var;
        this.c = sz6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        sz6 sz6Var = this.c;
        n07 n07Var = this.e;
        pm4 pm4Var = this.b;
        switch (b) {
            case 0:
                pm4Var.X(n07Var, sz6Var, arrayList);
                break;
            default:
                pm4Var.X(n07Var, sz6Var, arrayList);
                break;
        }
    }
}

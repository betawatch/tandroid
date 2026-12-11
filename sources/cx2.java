// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class cx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ cx2(px2 px2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = px2Var;
        this.d = arrayList;
        this.c = hashMap;
        this.e = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.e;
        HashMap hashMap2 = this.c;
        ArrayList arrayList = this.d;
        px2 px2Var = this.b;
        switch (b) {
            case 0:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                px2Var.N();
                px2Var.getNotificationCenter().k(25, new Object[0]);
                px2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                px2Var.N();
                px2Var.getNotificationCenter().k(25, new Object[0]);
                px2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                px2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                px2Var.d0 = arrayList;
                px2Var.e0 = hashMap2;
                px2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ cx2(px2 px2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = px2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ uz2(h03 h03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = h03Var;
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
        h03 h03Var = this.b;
        switch (b) {
            case 0:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                h03Var.N();
                h03Var.getNotificationCenter().k(25, new Object[0]);
                h03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                h03Var.N();
                h03Var.getNotificationCenter().k(25, new Object[0]);
                h03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                h03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                h03Var.g0 = arrayList;
                h03Var.h0 = hashMap2;
                h03Var.f0 = hashMap;
                break;
        }
    }

    public /* synthetic */ uz2(h03 h03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = h03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

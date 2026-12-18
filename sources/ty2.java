// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ty2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ ty2(gz2 gz2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = gz2Var;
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
        gz2 gz2Var = this.b;
        switch (b) {
            case 0:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                gz2Var.N();
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                gz2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                gz2Var.N();
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                gz2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                gz2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                gz2Var.g0 = arrayList;
                gz2Var.h0 = hashMap2;
                gz2Var.f0 = hashMap;
                break;
        }
    }

    public /* synthetic */ ty2(gz2 gz2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = gz2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

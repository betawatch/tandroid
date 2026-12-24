// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class mx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ mx2(yx2 yx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = yx2Var;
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
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                yx2Var.N();
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                yx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                yx2Var.N();
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                yx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                yx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                yx2Var.d0 = arrayList;
                yx2Var.e0 = hashMap2;
                yx2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ mx2(yx2 yx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = yx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

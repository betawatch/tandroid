// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class px2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ px2(by2 by2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = by2Var;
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
        by2 by2Var = this.b;
        switch (b) {
            case 0:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                by2Var.N();
                by2Var.getNotificationCenter().k(25, new Object[0]);
                by2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                by2Var.N();
                by2Var.getNotificationCenter().k(25, new Object[0]);
                by2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                by2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                by2Var.d0 = arrayList;
                by2Var.e0 = hashMap2;
                by2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ px2(by2 by2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = by2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

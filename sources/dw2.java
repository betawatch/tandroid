// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ dw2(rw2 rw2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = rw2Var;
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
        rw2 rw2Var = this.b;
        switch (b) {
            case 0:
                rw2Var.E(hashMap2, arrayList, hashMap, true);
                rw2Var.N();
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                rw2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                rw2Var.E(hashMap2, arrayList, hashMap, true);
                rw2Var.N();
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                rw2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                rw2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                rw2Var.E(hashMap2, arrayList, hashMap, true);
                rw2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                rw2Var.d0 = arrayList;
                rw2Var.e0 = hashMap2;
                rw2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ dw2(rw2 rw2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = rw2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

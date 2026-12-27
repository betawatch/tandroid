// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class nz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ nz2(a03 a03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = a03Var;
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
        a03 a03Var = this.b;
        switch (b) {
            case 0:
                a03Var.E(hashMap2, arrayList, hashMap, true);
                a03Var.N();
                a03Var.getNotificationCenter().k(25, new Object[0]);
                a03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                a03Var.E(hashMap2, arrayList, hashMap, true);
                a03Var.N();
                a03Var.getNotificationCenter().k(25, new Object[0]);
                a03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                a03Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                a03Var.E(hashMap2, arrayList, hashMap, true);
                a03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                a03Var.g0 = arrayList;
                a03Var.h0 = hashMap2;
                a03Var.f0 = hashMap;
                break;
        }
    }

    public /* synthetic */ nz2(a03 a03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = a03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

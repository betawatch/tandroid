// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class oz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ oz2(b03 b03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = b03Var;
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
        b03 b03Var = this.b;
        switch (b) {
            case 0:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                b03Var.N();
                b03Var.getNotificationCenter().k(25, new Object[0]);
                b03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                b03Var.N();
                b03Var.getNotificationCenter().k(25, new Object[0]);
                b03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                b03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                b03Var.g0 = arrayList;
                b03Var.h0 = hashMap2;
                b03Var.f0 = hashMap;
                break;
        }
    }

    public /* synthetic */ oz2(b03 b03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = b03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

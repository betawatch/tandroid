// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class bw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ bw2(pw2 pw2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = pw2Var;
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
        pw2 pw2Var = this.b;
        switch (b) {
            case 0:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                pw2Var.N();
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                pw2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                pw2Var.N();
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                pw2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                pw2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                pw2Var.d0 = arrayList;
                pw2Var.e0 = hashMap2;
                pw2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ bw2(pw2 pw2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = pw2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

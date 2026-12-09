// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ ex2(sx2 sx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = sx2Var;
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
        sx2 sx2Var = this.b;
        switch (b) {
            case 0:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                sx2Var.N();
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                sx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                sx2Var.N();
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                sx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                sx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                sx2Var.d0 = arrayList;
                sx2Var.e0 = hashMap2;
                sx2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ ex2(sx2 sx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = sx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

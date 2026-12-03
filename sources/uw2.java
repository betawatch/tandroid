// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class uw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ uw2(ix2 ix2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = ix2Var;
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
        ix2 ix2Var = this.b;
        switch (b) {
            case 0:
                ix2Var.E(hashMap2, arrayList, hashMap, true);
                ix2Var.N();
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                ix2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                ix2Var.E(hashMap2, arrayList, hashMap, true);
                ix2Var.N();
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                ix2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                ix2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                ix2Var.E(hashMap2, arrayList, hashMap, true);
                ix2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                ix2Var.d0 = arrayList;
                ix2Var.e0 = hashMap2;
                ix2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ uw2(ix2 ix2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = ix2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

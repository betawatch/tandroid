// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ gv2(uv2 uv2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = uv2Var;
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
        uv2 uv2Var = this.b;
        switch (b) {
            case 0:
                uv2Var.E(hashMap2, arrayList, hashMap, true);
                uv2Var.N();
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                uv2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                uv2Var.E(hashMap2, arrayList, hashMap, true);
                uv2Var.N();
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                uv2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                uv2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                uv2Var.E(hashMap2, arrayList, hashMap, true);
                uv2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                uv2Var.d0 = arrayList;
                uv2Var.e0 = hashMap2;
                uv2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ gv2(uv2 uv2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = uv2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class iv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ iv2(wv2 wv2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = wv2Var;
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
        wv2 wv2Var = this.b;
        switch (b) {
            case 0:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                wv2Var.N();
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                wv2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                wv2Var.N();
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                wv2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                wv2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                wv2Var.d0 = arrayList;
                wv2Var.e0 = hashMap2;
                wv2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ iv2(wv2 wv2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = wv2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

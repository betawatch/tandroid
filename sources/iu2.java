// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class iu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ iu2(wu2 wu2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = wu2Var;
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
        wu2 wu2Var = this.b;
        switch (b) {
            case 0:
                wu2Var.E(hashMap2, arrayList, hashMap, true);
                wu2Var.N();
                wu2Var.getNotificationCenter().k(25, new Object[0]);
                wu2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                wu2Var.E(hashMap2, arrayList, hashMap, true);
                wu2Var.N();
                wu2Var.getNotificationCenter().k(25, new Object[0]);
                wu2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                wu2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                wu2Var.E(hashMap2, arrayList, hashMap, true);
                wu2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                wu2Var.g0 = arrayList;
                wu2Var.h0 = hashMap2;
                wu2Var.f0 = hashMap;
                break;
        }
    }

    public /* synthetic */ iu2(wu2 wu2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = wu2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}

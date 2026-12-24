// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kz7 {
    public static final SparseArray a;
    public static final /* synthetic */ kz7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    kz7 EF0;

    static {
        kz7 kz7Var = new kz7("MOBILE", 0);
        kz7 kz7Var2 = new kz7("WIFI", 1);
        kz7 kz7Var3 = new kz7("MOBILE_MMS", 2);
        kz7 kz7Var4 = new kz7("MOBILE_SUPL", 3);
        kz7 kz7Var5 = new kz7("MOBILE_DUN", 4);
        kz7 kz7Var6 = new kz7("MOBILE_HIPRI", 5);
        kz7 kz7Var7 = new kz7("WIMAX", 6);
        kz7 kz7Var8 = new kz7("BLUETOOTH", 7);
        kz7 kz7Var9 = new kz7("DUMMY", 8);
        kz7 kz7Var10 = new kz7("ETHERNET", 9);
        kz7 kz7Var11 = new kz7("MOBILE_FOTA", 10);
        kz7 kz7Var12 = new kz7("MOBILE_IMS", 11);
        kz7 kz7Var13 = new kz7("MOBILE_CBS", 12);
        kz7 kz7Var14 = new kz7("WIFI_P2P", 13);
        kz7 kz7Var15 = new kz7("MOBILE_IA", 14);
        kz7 kz7Var16 = new kz7("MOBILE_EMERGENCY", 15);
        kz7 kz7Var17 = new kz7("PROXY", 16);
        kz7 kz7Var18 = new kz7("VPN", 17);
        kz7 kz7Var19 = new kz7("NONE", 18);
        b = new kz7[]{kz7Var, kz7Var2, kz7Var3, kz7Var4, kz7Var5, kz7Var6, kz7Var7, kz7Var8, kz7Var9, kz7Var10, kz7Var11, kz7Var12, kz7Var13, kz7Var14, kz7Var15, kz7Var16, kz7Var17, kz7Var18, kz7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, kz7Var);
        sparseArray.put(1, kz7Var2);
        sparseArray.put(2, kz7Var3);
        sparseArray.put(3, kz7Var4);
        sparseArray.put(4, kz7Var5);
        sparseArray.put(5, kz7Var6);
        sparseArray.put(6, kz7Var7);
        sparseArray.put(7, kz7Var8);
        sparseArray.put(8, kz7Var9);
        sparseArray.put(9, kz7Var10);
        sparseArray.put(10, kz7Var11);
        sparseArray.put(11, kz7Var12);
        sparseArray.put(12, kz7Var13);
        sparseArray.put(13, kz7Var14);
        sparseArray.put(14, kz7Var15);
        sparseArray.put(15, kz7Var16);
        sparseArray.put(16, kz7Var17);
        sparseArray.put(17, kz7Var18);
        sparseArray.put(-1, kz7Var19);
    }

    public static kz7 valueOf(String str) {
        return (kz7) Enum.valueOf(kz7.class, str);
    }

    public static kz7[] values() {
        return (kz7[]) b.clone();
    }
}

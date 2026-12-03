// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ip7 {
    public static final SparseArray a;
    public static final /* synthetic */ ip7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ip7 EF0;

    static {
        ip7 ip7Var = new ip7("MOBILE", 0);
        ip7 ip7Var2 = new ip7("WIFI", 1);
        ip7 ip7Var3 = new ip7("MOBILE_MMS", 2);
        ip7 ip7Var4 = new ip7("MOBILE_SUPL", 3);
        ip7 ip7Var5 = new ip7("MOBILE_DUN", 4);
        ip7 ip7Var6 = new ip7("MOBILE_HIPRI", 5);
        ip7 ip7Var7 = new ip7("WIMAX", 6);
        ip7 ip7Var8 = new ip7("BLUETOOTH", 7);
        ip7 ip7Var9 = new ip7("DUMMY", 8);
        ip7 ip7Var10 = new ip7("ETHERNET", 9);
        ip7 ip7Var11 = new ip7("MOBILE_FOTA", 10);
        ip7 ip7Var12 = new ip7("MOBILE_IMS", 11);
        ip7 ip7Var13 = new ip7("MOBILE_CBS", 12);
        ip7 ip7Var14 = new ip7("WIFI_P2P", 13);
        ip7 ip7Var15 = new ip7("MOBILE_IA", 14);
        ip7 ip7Var16 = new ip7("MOBILE_EMERGENCY", 15);
        ip7 ip7Var17 = new ip7("PROXY", 16);
        ip7 ip7Var18 = new ip7("VPN", 17);
        ip7 ip7Var19 = new ip7("NONE", 18);
        b = new ip7[]{ip7Var, ip7Var2, ip7Var3, ip7Var4, ip7Var5, ip7Var6, ip7Var7, ip7Var8, ip7Var9, ip7Var10, ip7Var11, ip7Var12, ip7Var13, ip7Var14, ip7Var15, ip7Var16, ip7Var17, ip7Var18, ip7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ip7Var);
        sparseArray.put(1, ip7Var2);
        sparseArray.put(2, ip7Var3);
        sparseArray.put(3, ip7Var4);
        sparseArray.put(4, ip7Var5);
        sparseArray.put(5, ip7Var6);
        sparseArray.put(6, ip7Var7);
        sparseArray.put(7, ip7Var8);
        sparseArray.put(8, ip7Var9);
        sparseArray.put(9, ip7Var10);
        sparseArray.put(10, ip7Var11);
        sparseArray.put(11, ip7Var12);
        sparseArray.put(12, ip7Var13);
        sparseArray.put(13, ip7Var14);
        sparseArray.put(14, ip7Var15);
        sparseArray.put(15, ip7Var16);
        sparseArray.put(16, ip7Var17);
        sparseArray.put(17, ip7Var18);
        sparseArray.put(-1, ip7Var19);
    }

    public static ip7 valueOf(String str) {
        return (ip7) Enum.valueOf(ip7.class, str);
    }

    public static ip7[] values() {
        return (ip7[]) b.clone();
    }
}

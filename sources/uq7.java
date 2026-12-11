// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uq7 {
    public static final SparseArray a;
    public static final /* synthetic */ uq7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    uq7 EF0;

    static {
        uq7 uq7Var = new uq7("MOBILE", 0);
        uq7 uq7Var2 = new uq7("WIFI", 1);
        uq7 uq7Var3 = new uq7("MOBILE_MMS", 2);
        uq7 uq7Var4 = new uq7("MOBILE_SUPL", 3);
        uq7 uq7Var5 = new uq7("MOBILE_DUN", 4);
        uq7 uq7Var6 = new uq7("MOBILE_HIPRI", 5);
        uq7 uq7Var7 = new uq7("WIMAX", 6);
        uq7 uq7Var8 = new uq7("BLUETOOTH", 7);
        uq7 uq7Var9 = new uq7("DUMMY", 8);
        uq7 uq7Var10 = new uq7("ETHERNET", 9);
        uq7 uq7Var11 = new uq7("MOBILE_FOTA", 10);
        uq7 uq7Var12 = new uq7("MOBILE_IMS", 11);
        uq7 uq7Var13 = new uq7("MOBILE_CBS", 12);
        uq7 uq7Var14 = new uq7("WIFI_P2P", 13);
        uq7 uq7Var15 = new uq7("MOBILE_IA", 14);
        uq7 uq7Var16 = new uq7("MOBILE_EMERGENCY", 15);
        uq7 uq7Var17 = new uq7("PROXY", 16);
        uq7 uq7Var18 = new uq7("VPN", 17);
        uq7 uq7Var19 = new uq7("NONE", 18);
        b = new uq7[]{uq7Var, uq7Var2, uq7Var3, uq7Var4, uq7Var5, uq7Var6, uq7Var7, uq7Var8, uq7Var9, uq7Var10, uq7Var11, uq7Var12, uq7Var13, uq7Var14, uq7Var15, uq7Var16, uq7Var17, uq7Var18, uq7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, uq7Var);
        sparseArray.put(1, uq7Var2);
        sparseArray.put(2, uq7Var3);
        sparseArray.put(3, uq7Var4);
        sparseArray.put(4, uq7Var5);
        sparseArray.put(5, uq7Var6);
        sparseArray.put(6, uq7Var7);
        sparseArray.put(7, uq7Var8);
        sparseArray.put(8, uq7Var9);
        sparseArray.put(9, uq7Var10);
        sparseArray.put(10, uq7Var11);
        sparseArray.put(11, uq7Var12);
        sparseArray.put(12, uq7Var13);
        sparseArray.put(13, uq7Var14);
        sparseArray.put(14, uq7Var15);
        sparseArray.put(15, uq7Var16);
        sparseArray.put(16, uq7Var17);
        sparseArray.put(17, uq7Var18);
        sparseArray.put(-1, uq7Var19);
    }

    public static uq7 valueOf(String str) {
        return (uq7) Enum.valueOf(uq7.class, str);
    }

    public static uq7[] values() {
        return (uq7[]) b.clone();
    }
}

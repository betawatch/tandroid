// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ur7 {
    public static final SparseArray a;
    public static final /* synthetic */ ur7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ur7 EF0;

    static {
        ur7 ur7Var = new ur7("MOBILE", 0);
        ur7 ur7Var2 = new ur7("WIFI", 1);
        ur7 ur7Var3 = new ur7("MOBILE_MMS", 2);
        ur7 ur7Var4 = new ur7("MOBILE_SUPL", 3);
        ur7 ur7Var5 = new ur7("MOBILE_DUN", 4);
        ur7 ur7Var6 = new ur7("MOBILE_HIPRI", 5);
        ur7 ur7Var7 = new ur7("WIMAX", 6);
        ur7 ur7Var8 = new ur7("BLUETOOTH", 7);
        ur7 ur7Var9 = new ur7("DUMMY", 8);
        ur7 ur7Var10 = new ur7("ETHERNET", 9);
        ur7 ur7Var11 = new ur7("MOBILE_FOTA", 10);
        ur7 ur7Var12 = new ur7("MOBILE_IMS", 11);
        ur7 ur7Var13 = new ur7("MOBILE_CBS", 12);
        ur7 ur7Var14 = new ur7("WIFI_P2P", 13);
        ur7 ur7Var15 = new ur7("MOBILE_IA", 14);
        ur7 ur7Var16 = new ur7("MOBILE_EMERGENCY", 15);
        ur7 ur7Var17 = new ur7("PROXY", 16);
        ur7 ur7Var18 = new ur7("VPN", 17);
        ur7 ur7Var19 = new ur7("NONE", 18);
        b = new ur7[]{ur7Var, ur7Var2, ur7Var3, ur7Var4, ur7Var5, ur7Var6, ur7Var7, ur7Var8, ur7Var9, ur7Var10, ur7Var11, ur7Var12, ur7Var13, ur7Var14, ur7Var15, ur7Var16, ur7Var17, ur7Var18, ur7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ur7Var);
        sparseArray.put(1, ur7Var2);
        sparseArray.put(2, ur7Var3);
        sparseArray.put(3, ur7Var4);
        sparseArray.put(4, ur7Var5);
        sparseArray.put(5, ur7Var6);
        sparseArray.put(6, ur7Var7);
        sparseArray.put(7, ur7Var8);
        sparseArray.put(8, ur7Var9);
        sparseArray.put(9, ur7Var10);
        sparseArray.put(10, ur7Var11);
        sparseArray.put(11, ur7Var12);
        sparseArray.put(12, ur7Var13);
        sparseArray.put(13, ur7Var14);
        sparseArray.put(14, ur7Var15);
        sparseArray.put(15, ur7Var16);
        sparseArray.put(16, ur7Var17);
        sparseArray.put(17, ur7Var18);
        sparseArray.put(-1, ur7Var19);
    }

    public static ur7 valueOf(String str) {
        return (ur7) Enum.valueOf(ur7.class, str);
    }

    public static ur7[] values() {
        return (ur7[]) b.clone();
    }
}

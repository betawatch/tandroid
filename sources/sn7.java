// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sn7 {
    public static final SparseArray a;
    public static final /* synthetic */ sn7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    sn7 EF0;

    static {
        sn7 sn7Var = new sn7("MOBILE", 0);
        sn7 sn7Var2 = new sn7("WIFI", 1);
        sn7 sn7Var3 = new sn7("MOBILE_MMS", 2);
        sn7 sn7Var4 = new sn7("MOBILE_SUPL", 3);
        sn7 sn7Var5 = new sn7("MOBILE_DUN", 4);
        sn7 sn7Var6 = new sn7("MOBILE_HIPRI", 5);
        sn7 sn7Var7 = new sn7("WIMAX", 6);
        sn7 sn7Var8 = new sn7("BLUETOOTH", 7);
        sn7 sn7Var9 = new sn7("DUMMY", 8);
        sn7 sn7Var10 = new sn7("ETHERNET", 9);
        sn7 sn7Var11 = new sn7("MOBILE_FOTA", 10);
        sn7 sn7Var12 = new sn7("MOBILE_IMS", 11);
        sn7 sn7Var13 = new sn7("MOBILE_CBS", 12);
        sn7 sn7Var14 = new sn7("WIFI_P2P", 13);
        sn7 sn7Var15 = new sn7("MOBILE_IA", 14);
        sn7 sn7Var16 = new sn7("MOBILE_EMERGENCY", 15);
        sn7 sn7Var17 = new sn7("PROXY", 16);
        sn7 sn7Var18 = new sn7("VPN", 17);
        sn7 sn7Var19 = new sn7("NONE", 18);
        b = new sn7[]{sn7Var, sn7Var2, sn7Var3, sn7Var4, sn7Var5, sn7Var6, sn7Var7, sn7Var8, sn7Var9, sn7Var10, sn7Var11, sn7Var12, sn7Var13, sn7Var14, sn7Var15, sn7Var16, sn7Var17, sn7Var18, sn7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, sn7Var);
        sparseArray.put(1, sn7Var2);
        sparseArray.put(2, sn7Var3);
        sparseArray.put(3, sn7Var4);
        sparseArray.put(4, sn7Var5);
        sparseArray.put(5, sn7Var6);
        sparseArray.put(6, sn7Var7);
        sparseArray.put(7, sn7Var8);
        sparseArray.put(8, sn7Var9);
        sparseArray.put(9, sn7Var10);
        sparseArray.put(10, sn7Var11);
        sparseArray.put(11, sn7Var12);
        sparseArray.put(12, sn7Var13);
        sparseArray.put(13, sn7Var14);
        sparseArray.put(14, sn7Var15);
        sparseArray.put(15, sn7Var16);
        sparseArray.put(16, sn7Var17);
        sparseArray.put(17, sn7Var18);
        sparseArray.put(-1, sn7Var19);
    }

    public static sn7 valueOf(String str) {
        return (sn7) Enum.valueOf(sn7.class, str);
    }

    public static sn7[] values() {
        return (sn7[]) b.clone();
    }
}

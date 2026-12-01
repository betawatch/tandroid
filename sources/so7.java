// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class so7 {
    public static final SparseArray a;
    public static final /* synthetic */ so7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    so7 EF0;

    static {
        so7 so7Var = new so7("MOBILE", 0);
        so7 so7Var2 = new so7("WIFI", 1);
        so7 so7Var3 = new so7("MOBILE_MMS", 2);
        so7 so7Var4 = new so7("MOBILE_SUPL", 3);
        so7 so7Var5 = new so7("MOBILE_DUN", 4);
        so7 so7Var6 = new so7("MOBILE_HIPRI", 5);
        so7 so7Var7 = new so7("WIMAX", 6);
        so7 so7Var8 = new so7("BLUETOOTH", 7);
        so7 so7Var9 = new so7("DUMMY", 8);
        so7 so7Var10 = new so7("ETHERNET", 9);
        so7 so7Var11 = new so7("MOBILE_FOTA", 10);
        so7 so7Var12 = new so7("MOBILE_IMS", 11);
        so7 so7Var13 = new so7("MOBILE_CBS", 12);
        so7 so7Var14 = new so7("WIFI_P2P", 13);
        so7 so7Var15 = new so7("MOBILE_IA", 14);
        so7 so7Var16 = new so7("MOBILE_EMERGENCY", 15);
        so7 so7Var17 = new so7("PROXY", 16);
        so7 so7Var18 = new so7("VPN", 17);
        so7 so7Var19 = new so7("NONE", 18);
        b = new so7[]{so7Var, so7Var2, so7Var3, so7Var4, so7Var5, so7Var6, so7Var7, so7Var8, so7Var9, so7Var10, so7Var11, so7Var12, so7Var13, so7Var14, so7Var15, so7Var16, so7Var17, so7Var18, so7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, so7Var);
        sparseArray.put(1, so7Var2);
        sparseArray.put(2, so7Var3);
        sparseArray.put(3, so7Var4);
        sparseArray.put(4, so7Var5);
        sparseArray.put(5, so7Var6);
        sparseArray.put(6, so7Var7);
        sparseArray.put(7, so7Var8);
        sparseArray.put(8, so7Var9);
        sparseArray.put(9, so7Var10);
        sparseArray.put(10, so7Var11);
        sparseArray.put(11, so7Var12);
        sparseArray.put(12, so7Var13);
        sparseArray.put(13, so7Var14);
        sparseArray.put(14, so7Var15);
        sparseArray.put(15, so7Var16);
        sparseArray.put(16, so7Var17);
        sparseArray.put(17, so7Var18);
        sparseArray.put(-1, so7Var19);
    }

    public static so7 valueOf(String str) {
        return (so7) Enum.valueOf(so7.class, str);
    }

    public static so7[] values() {
        return (so7[]) b.clone();
    }
}

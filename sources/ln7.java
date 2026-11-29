// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ln7 {
    public static final SparseArray a;
    public static final /* synthetic */ ln7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ln7 EF0;

    static {
        ln7 ln7Var = new ln7("MOBILE", 0);
        ln7 ln7Var2 = new ln7("WIFI", 1);
        ln7 ln7Var3 = new ln7("MOBILE_MMS", 2);
        ln7 ln7Var4 = new ln7("MOBILE_SUPL", 3);
        ln7 ln7Var5 = new ln7("MOBILE_DUN", 4);
        ln7 ln7Var6 = new ln7("MOBILE_HIPRI", 5);
        ln7 ln7Var7 = new ln7("WIMAX", 6);
        ln7 ln7Var8 = new ln7("BLUETOOTH", 7);
        ln7 ln7Var9 = new ln7("DUMMY", 8);
        ln7 ln7Var10 = new ln7("ETHERNET", 9);
        ln7 ln7Var11 = new ln7("MOBILE_FOTA", 10);
        ln7 ln7Var12 = new ln7("MOBILE_IMS", 11);
        ln7 ln7Var13 = new ln7("MOBILE_CBS", 12);
        ln7 ln7Var14 = new ln7("WIFI_P2P", 13);
        ln7 ln7Var15 = new ln7("MOBILE_IA", 14);
        ln7 ln7Var16 = new ln7("MOBILE_EMERGENCY", 15);
        ln7 ln7Var17 = new ln7("PROXY", 16);
        ln7 ln7Var18 = new ln7("VPN", 17);
        ln7 ln7Var19 = new ln7("NONE", 18);
        b = new ln7[]{ln7Var, ln7Var2, ln7Var3, ln7Var4, ln7Var5, ln7Var6, ln7Var7, ln7Var8, ln7Var9, ln7Var10, ln7Var11, ln7Var12, ln7Var13, ln7Var14, ln7Var15, ln7Var16, ln7Var17, ln7Var18, ln7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ln7Var);
        sparseArray.put(1, ln7Var2);
        sparseArray.put(2, ln7Var3);
        sparseArray.put(3, ln7Var4);
        sparseArray.put(4, ln7Var5);
        sparseArray.put(5, ln7Var6);
        sparseArray.put(6, ln7Var7);
        sparseArray.put(7, ln7Var8);
        sparseArray.put(8, ln7Var9);
        sparseArray.put(9, ln7Var10);
        sparseArray.put(10, ln7Var11);
        sparseArray.put(11, ln7Var12);
        sparseArray.put(12, ln7Var13);
        sparseArray.put(13, ln7Var14);
        sparseArray.put(14, ln7Var15);
        sparseArray.put(15, ln7Var16);
        sparseArray.put(16, ln7Var17);
        sparseArray.put(17, ln7Var18);
        sparseArray.put(-1, ln7Var19);
    }

    public static ln7 valueOf(String str) {
        return (ln7) Enum.valueOf(ln7.class, str);
    }

    public static ln7[] values() {
        return (ln7[]) b.clone();
    }
}

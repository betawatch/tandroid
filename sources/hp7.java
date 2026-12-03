// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hp7 {
    public static final SparseArray a;
    public static final /* synthetic */ hp7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    hp7 EF0;

    static {
        hp7 hp7Var = new hp7("MOBILE", 0);
        hp7 hp7Var2 = new hp7("WIFI", 1);
        hp7 hp7Var3 = new hp7("MOBILE_MMS", 2);
        hp7 hp7Var4 = new hp7("MOBILE_SUPL", 3);
        hp7 hp7Var5 = new hp7("MOBILE_DUN", 4);
        hp7 hp7Var6 = new hp7("MOBILE_HIPRI", 5);
        hp7 hp7Var7 = new hp7("WIMAX", 6);
        hp7 hp7Var8 = new hp7("BLUETOOTH", 7);
        hp7 hp7Var9 = new hp7("DUMMY", 8);
        hp7 hp7Var10 = new hp7("ETHERNET", 9);
        hp7 hp7Var11 = new hp7("MOBILE_FOTA", 10);
        hp7 hp7Var12 = new hp7("MOBILE_IMS", 11);
        hp7 hp7Var13 = new hp7("MOBILE_CBS", 12);
        hp7 hp7Var14 = new hp7("WIFI_P2P", 13);
        hp7 hp7Var15 = new hp7("MOBILE_IA", 14);
        hp7 hp7Var16 = new hp7("MOBILE_EMERGENCY", 15);
        hp7 hp7Var17 = new hp7("PROXY", 16);
        hp7 hp7Var18 = new hp7("VPN", 17);
        hp7 hp7Var19 = new hp7("NONE", 18);
        b = new hp7[]{hp7Var, hp7Var2, hp7Var3, hp7Var4, hp7Var5, hp7Var6, hp7Var7, hp7Var8, hp7Var9, hp7Var10, hp7Var11, hp7Var12, hp7Var13, hp7Var14, hp7Var15, hp7Var16, hp7Var17, hp7Var18, hp7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, hp7Var);
        sparseArray.put(1, hp7Var2);
        sparseArray.put(2, hp7Var3);
        sparseArray.put(3, hp7Var4);
        sparseArray.put(4, hp7Var5);
        sparseArray.put(5, hp7Var6);
        sparseArray.put(6, hp7Var7);
        sparseArray.put(7, hp7Var8);
        sparseArray.put(8, hp7Var9);
        sparseArray.put(9, hp7Var10);
        sparseArray.put(10, hp7Var11);
        sparseArray.put(11, hp7Var12);
        sparseArray.put(12, hp7Var13);
        sparseArray.put(13, hp7Var14);
        sparseArray.put(14, hp7Var15);
        sparseArray.put(15, hp7Var16);
        sparseArray.put(16, hp7Var17);
        sparseArray.put(17, hp7Var18);
        sparseArray.put(-1, hp7Var19);
    }

    public static hp7 valueOf(String str) {
        return (hp7) Enum.valueOf(hp7.class, str);
    }

    public static hp7[] values() {
        return (hp7[]) b.clone();
    }
}

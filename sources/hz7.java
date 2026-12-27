// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hz7 {
    public static final SparseArray a;
    public static final /* synthetic */ hz7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    hz7 EF0;

    static {
        hz7 hz7Var = new hz7("MOBILE", 0);
        hz7 hz7Var2 = new hz7("WIFI", 1);
        hz7 hz7Var3 = new hz7("MOBILE_MMS", 2);
        hz7 hz7Var4 = new hz7("MOBILE_SUPL", 3);
        hz7 hz7Var5 = new hz7("MOBILE_DUN", 4);
        hz7 hz7Var6 = new hz7("MOBILE_HIPRI", 5);
        hz7 hz7Var7 = new hz7("WIMAX", 6);
        hz7 hz7Var8 = new hz7("BLUETOOTH", 7);
        hz7 hz7Var9 = new hz7("DUMMY", 8);
        hz7 hz7Var10 = new hz7("ETHERNET", 9);
        hz7 hz7Var11 = new hz7("MOBILE_FOTA", 10);
        hz7 hz7Var12 = new hz7("MOBILE_IMS", 11);
        hz7 hz7Var13 = new hz7("MOBILE_CBS", 12);
        hz7 hz7Var14 = new hz7("WIFI_P2P", 13);
        hz7 hz7Var15 = new hz7("MOBILE_IA", 14);
        hz7 hz7Var16 = new hz7("MOBILE_EMERGENCY", 15);
        hz7 hz7Var17 = new hz7("PROXY", 16);
        hz7 hz7Var18 = new hz7("VPN", 17);
        hz7 hz7Var19 = new hz7("NONE", 18);
        b = new hz7[]{hz7Var, hz7Var2, hz7Var3, hz7Var4, hz7Var5, hz7Var6, hz7Var7, hz7Var8, hz7Var9, hz7Var10, hz7Var11, hz7Var12, hz7Var13, hz7Var14, hz7Var15, hz7Var16, hz7Var17, hz7Var18, hz7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, hz7Var);
        sparseArray.put(1, hz7Var2);
        sparseArray.put(2, hz7Var3);
        sparseArray.put(3, hz7Var4);
        sparseArray.put(4, hz7Var5);
        sparseArray.put(5, hz7Var6);
        sparseArray.put(6, hz7Var7);
        sparseArray.put(7, hz7Var8);
        sparseArray.put(8, hz7Var9);
        sparseArray.put(9, hz7Var10);
        sparseArray.put(10, hz7Var11);
        sparseArray.put(11, hz7Var12);
        sparseArray.put(12, hz7Var13);
        sparseArray.put(13, hz7Var14);
        sparseArray.put(14, hz7Var15);
        sparseArray.put(15, hz7Var16);
        sparseArray.put(16, hz7Var17);
        sparseArray.put(17, hz7Var18);
        sparseArray.put(-1, hz7Var19);
    }

    public static hz7 valueOf(String str) {
        return (hz7) Enum.valueOf(hz7.class, str);
    }

    public static hz7[] values() {
        return (hz7[]) b.clone();
    }
}

// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bs7 {
    public static final SparseArray a;
    public static final /* synthetic */ bs7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    bs7 EF0;

    static {
        bs7 bs7Var = new bs7("MOBILE", 0);
        bs7 bs7Var2 = new bs7("WIFI", 1);
        bs7 bs7Var3 = new bs7("MOBILE_MMS", 2);
        bs7 bs7Var4 = new bs7("MOBILE_SUPL", 3);
        bs7 bs7Var5 = new bs7("MOBILE_DUN", 4);
        bs7 bs7Var6 = new bs7("MOBILE_HIPRI", 5);
        bs7 bs7Var7 = new bs7("WIMAX", 6);
        bs7 bs7Var8 = new bs7("BLUETOOTH", 7);
        bs7 bs7Var9 = new bs7("DUMMY", 8);
        bs7 bs7Var10 = new bs7("ETHERNET", 9);
        bs7 bs7Var11 = new bs7("MOBILE_FOTA", 10);
        bs7 bs7Var12 = new bs7("MOBILE_IMS", 11);
        bs7 bs7Var13 = new bs7("MOBILE_CBS", 12);
        bs7 bs7Var14 = new bs7("WIFI_P2P", 13);
        bs7 bs7Var15 = new bs7("MOBILE_IA", 14);
        bs7 bs7Var16 = new bs7("MOBILE_EMERGENCY", 15);
        bs7 bs7Var17 = new bs7("PROXY", 16);
        bs7 bs7Var18 = new bs7("VPN", 17);
        bs7 bs7Var19 = new bs7("NONE", 18);
        b = new bs7[]{bs7Var, bs7Var2, bs7Var3, bs7Var4, bs7Var5, bs7Var6, bs7Var7, bs7Var8, bs7Var9, bs7Var10, bs7Var11, bs7Var12, bs7Var13, bs7Var14, bs7Var15, bs7Var16, bs7Var17, bs7Var18, bs7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, bs7Var);
        sparseArray.put(1, bs7Var2);
        sparseArray.put(2, bs7Var3);
        sparseArray.put(3, bs7Var4);
        sparseArray.put(4, bs7Var5);
        sparseArray.put(5, bs7Var6);
        sparseArray.put(6, bs7Var7);
        sparseArray.put(7, bs7Var8);
        sparseArray.put(8, bs7Var9);
        sparseArray.put(9, bs7Var10);
        sparseArray.put(10, bs7Var11);
        sparseArray.put(11, bs7Var12);
        sparseArray.put(12, bs7Var13);
        sparseArray.put(13, bs7Var14);
        sparseArray.put(14, bs7Var15);
        sparseArray.put(15, bs7Var16);
        sparseArray.put(16, bs7Var17);
        sparseArray.put(17, bs7Var18);
        sparseArray.put(-1, bs7Var19);
    }

    public static bs7 valueOf(String str) {
        return (bs7) Enum.valueOf(bs7.class, str);
    }

    public static bs7[] values() {
        return (bs7[]) b.clone();
    }
}

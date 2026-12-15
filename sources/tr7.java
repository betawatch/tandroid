// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tr7 {
    public static final SparseArray a;
    public static final /* synthetic */ tr7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    tr7 EF0;

    static {
        tr7 tr7Var = new tr7("MOBILE", 0);
        tr7 tr7Var2 = new tr7("WIFI", 1);
        tr7 tr7Var3 = new tr7("MOBILE_MMS", 2);
        tr7 tr7Var4 = new tr7("MOBILE_SUPL", 3);
        tr7 tr7Var5 = new tr7("MOBILE_DUN", 4);
        tr7 tr7Var6 = new tr7("MOBILE_HIPRI", 5);
        tr7 tr7Var7 = new tr7("WIMAX", 6);
        tr7 tr7Var8 = new tr7("BLUETOOTH", 7);
        tr7 tr7Var9 = new tr7("DUMMY", 8);
        tr7 tr7Var10 = new tr7("ETHERNET", 9);
        tr7 tr7Var11 = new tr7("MOBILE_FOTA", 10);
        tr7 tr7Var12 = new tr7("MOBILE_IMS", 11);
        tr7 tr7Var13 = new tr7("MOBILE_CBS", 12);
        tr7 tr7Var14 = new tr7("WIFI_P2P", 13);
        tr7 tr7Var15 = new tr7("MOBILE_IA", 14);
        tr7 tr7Var16 = new tr7("MOBILE_EMERGENCY", 15);
        tr7 tr7Var17 = new tr7("PROXY", 16);
        tr7 tr7Var18 = new tr7("VPN", 17);
        tr7 tr7Var19 = new tr7("NONE", 18);
        b = new tr7[]{tr7Var, tr7Var2, tr7Var3, tr7Var4, tr7Var5, tr7Var6, tr7Var7, tr7Var8, tr7Var9, tr7Var10, tr7Var11, tr7Var12, tr7Var13, tr7Var14, tr7Var15, tr7Var16, tr7Var17, tr7Var18, tr7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, tr7Var);
        sparseArray.put(1, tr7Var2);
        sparseArray.put(2, tr7Var3);
        sparseArray.put(3, tr7Var4);
        sparseArray.put(4, tr7Var5);
        sparseArray.put(5, tr7Var6);
        sparseArray.put(6, tr7Var7);
        sparseArray.put(7, tr7Var8);
        sparseArray.put(8, tr7Var9);
        sparseArray.put(9, tr7Var10);
        sparseArray.put(10, tr7Var11);
        sparseArray.put(11, tr7Var12);
        sparseArray.put(12, tr7Var13);
        sparseArray.put(13, tr7Var14);
        sparseArray.put(14, tr7Var15);
        sparseArray.put(15, tr7Var16);
        sparseArray.put(16, tr7Var17);
        sparseArray.put(17, tr7Var18);
        sparseArray.put(-1, tr7Var19);
    }

    public static tr7 valueOf(String str) {
        return (tr7) Enum.valueOf(tr7.class, str);
    }

    public static tr7[] values() {
        return (tr7[]) b.clone();
    }
}

// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qm7 {
    public static final SparseArray a;
    public static final /* synthetic */ qm7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qm7 EF0;

    static {
        qm7 qm7Var = new qm7("MOBILE", 0);
        qm7 qm7Var2 = new qm7("WIFI", 1);
        qm7 qm7Var3 = new qm7("MOBILE_MMS", 2);
        qm7 qm7Var4 = new qm7("MOBILE_SUPL", 3);
        qm7 qm7Var5 = new qm7("MOBILE_DUN", 4);
        qm7 qm7Var6 = new qm7("MOBILE_HIPRI", 5);
        qm7 qm7Var7 = new qm7("WIMAX", 6);
        qm7 qm7Var8 = new qm7("BLUETOOTH", 7);
        qm7 qm7Var9 = new qm7("DUMMY", 8);
        qm7 qm7Var10 = new qm7("ETHERNET", 9);
        qm7 qm7Var11 = new qm7("MOBILE_FOTA", 10);
        qm7 qm7Var12 = new qm7("MOBILE_IMS", 11);
        qm7 qm7Var13 = new qm7("MOBILE_CBS", 12);
        qm7 qm7Var14 = new qm7("WIFI_P2P", 13);
        qm7 qm7Var15 = new qm7("MOBILE_IA", 14);
        qm7 qm7Var16 = new qm7("MOBILE_EMERGENCY", 15);
        qm7 qm7Var17 = new qm7("PROXY", 16);
        qm7 qm7Var18 = new qm7("VPN", 17);
        qm7 qm7Var19 = new qm7("NONE", 18);
        b = new qm7[]{qm7Var, qm7Var2, qm7Var3, qm7Var4, qm7Var5, qm7Var6, qm7Var7, qm7Var8, qm7Var9, qm7Var10, qm7Var11, qm7Var12, qm7Var13, qm7Var14, qm7Var15, qm7Var16, qm7Var17, qm7Var18, qm7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, qm7Var);
        sparseArray.put(1, qm7Var2);
        sparseArray.put(2, qm7Var3);
        sparseArray.put(3, qm7Var4);
        sparseArray.put(4, qm7Var5);
        sparseArray.put(5, qm7Var6);
        sparseArray.put(6, qm7Var7);
        sparseArray.put(7, qm7Var8);
        sparseArray.put(8, qm7Var9);
        sparseArray.put(9, qm7Var10);
        sparseArray.put(10, qm7Var11);
        sparseArray.put(11, qm7Var12);
        sparseArray.put(12, qm7Var13);
        sparseArray.put(13, qm7Var14);
        sparseArray.put(14, qm7Var15);
        sparseArray.put(15, qm7Var16);
        sparseArray.put(16, qm7Var17);
        sparseArray.put(17, qm7Var18);
        sparseArray.put(-1, qm7Var19);
    }

    public static qm7 valueOf(String str) {
        return (qm7) Enum.valueOf(qm7.class, str);
    }

    public static qm7[] values() {
        return (qm7[]) b.clone();
    }
}

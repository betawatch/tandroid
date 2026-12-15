// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qr7 {
    public static final SparseArray a;
    public static final /* synthetic */ qr7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qr7 EF0;

    static {
        qr7 qr7Var = new qr7("MOBILE", 0);
        qr7 qr7Var2 = new qr7("WIFI", 1);
        qr7 qr7Var3 = new qr7("MOBILE_MMS", 2);
        qr7 qr7Var4 = new qr7("MOBILE_SUPL", 3);
        qr7 qr7Var5 = new qr7("MOBILE_DUN", 4);
        qr7 qr7Var6 = new qr7("MOBILE_HIPRI", 5);
        qr7 qr7Var7 = new qr7("WIMAX", 6);
        qr7 qr7Var8 = new qr7("BLUETOOTH", 7);
        qr7 qr7Var9 = new qr7("DUMMY", 8);
        qr7 qr7Var10 = new qr7("ETHERNET", 9);
        qr7 qr7Var11 = new qr7("MOBILE_FOTA", 10);
        qr7 qr7Var12 = new qr7("MOBILE_IMS", 11);
        qr7 qr7Var13 = new qr7("MOBILE_CBS", 12);
        qr7 qr7Var14 = new qr7("WIFI_P2P", 13);
        qr7 qr7Var15 = new qr7("MOBILE_IA", 14);
        qr7 qr7Var16 = new qr7("MOBILE_EMERGENCY", 15);
        qr7 qr7Var17 = new qr7("PROXY", 16);
        qr7 qr7Var18 = new qr7("VPN", 17);
        qr7 qr7Var19 = new qr7("NONE", 18);
        b = new qr7[]{qr7Var, qr7Var2, qr7Var3, qr7Var4, qr7Var5, qr7Var6, qr7Var7, qr7Var8, qr7Var9, qr7Var10, qr7Var11, qr7Var12, qr7Var13, qr7Var14, qr7Var15, qr7Var16, qr7Var17, qr7Var18, qr7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, qr7Var);
        sparseArray.put(1, qr7Var2);
        sparseArray.put(2, qr7Var3);
        sparseArray.put(3, qr7Var4);
        sparseArray.put(4, qr7Var5);
        sparseArray.put(5, qr7Var6);
        sparseArray.put(6, qr7Var7);
        sparseArray.put(7, qr7Var8);
        sparseArray.put(8, qr7Var9);
        sparseArray.put(9, qr7Var10);
        sparseArray.put(10, qr7Var11);
        sparseArray.put(11, qr7Var12);
        sparseArray.put(12, qr7Var13);
        sparseArray.put(13, qr7Var14);
        sparseArray.put(14, qr7Var15);
        sparseArray.put(15, qr7Var16);
        sparseArray.put(16, qr7Var17);
        sparseArray.put(17, qr7Var18);
        sparseArray.put(-1, qr7Var19);
    }

    public static qr7 valueOf(String str) {
        return (qr7) Enum.valueOf(qr7.class, str);
    }

    public static qr7[] values() {
        return (qr7[]) b.clone();
    }
}

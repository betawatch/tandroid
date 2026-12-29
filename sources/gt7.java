// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gt7 {
    public static final SparseArray a;
    public static final /* synthetic */ gt7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    gt7 EF0;

    static {
        gt7 gt7Var = new gt7("MOBILE", 0);
        gt7 gt7Var2 = new gt7("WIFI", 1);
        gt7 gt7Var3 = new gt7("MOBILE_MMS", 2);
        gt7 gt7Var4 = new gt7("MOBILE_SUPL", 3);
        gt7 gt7Var5 = new gt7("MOBILE_DUN", 4);
        gt7 gt7Var6 = new gt7("MOBILE_HIPRI", 5);
        gt7 gt7Var7 = new gt7("WIMAX", 6);
        gt7 gt7Var8 = new gt7("BLUETOOTH", 7);
        gt7 gt7Var9 = new gt7("DUMMY", 8);
        gt7 gt7Var10 = new gt7("ETHERNET", 9);
        gt7 gt7Var11 = new gt7("MOBILE_FOTA", 10);
        gt7 gt7Var12 = new gt7("MOBILE_IMS", 11);
        gt7 gt7Var13 = new gt7("MOBILE_CBS", 12);
        gt7 gt7Var14 = new gt7("WIFI_P2P", 13);
        gt7 gt7Var15 = new gt7("MOBILE_IA", 14);
        gt7 gt7Var16 = new gt7("MOBILE_EMERGENCY", 15);
        gt7 gt7Var17 = new gt7("PROXY", 16);
        gt7 gt7Var18 = new gt7("VPN", 17);
        gt7 gt7Var19 = new gt7("NONE", 18);
        b = new gt7[]{gt7Var, gt7Var2, gt7Var3, gt7Var4, gt7Var5, gt7Var6, gt7Var7, gt7Var8, gt7Var9, gt7Var10, gt7Var11, gt7Var12, gt7Var13, gt7Var14, gt7Var15, gt7Var16, gt7Var17, gt7Var18, gt7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, gt7Var);
        sparseArray.put(1, gt7Var2);
        sparseArray.put(2, gt7Var3);
        sparseArray.put(3, gt7Var4);
        sparseArray.put(4, gt7Var5);
        sparseArray.put(5, gt7Var6);
        sparseArray.put(6, gt7Var7);
        sparseArray.put(7, gt7Var8);
        sparseArray.put(8, gt7Var9);
        sparseArray.put(9, gt7Var10);
        sparseArray.put(10, gt7Var11);
        sparseArray.put(11, gt7Var12);
        sparseArray.put(12, gt7Var13);
        sparseArray.put(13, gt7Var14);
        sparseArray.put(14, gt7Var15);
        sparseArray.put(15, gt7Var16);
        sparseArray.put(16, gt7Var17);
        sparseArray.put(17, gt7Var18);
        sparseArray.put(-1, gt7Var19);
    }

    public static gt7 valueOf(String str) {
        return (gt7) Enum.valueOf(gt7.class, str);
    }

    public static gt7[] values() {
        return (gt7[]) b.clone();
    }
}

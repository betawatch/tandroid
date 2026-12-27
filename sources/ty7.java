// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ty7 {
    public static final SparseArray a;
    public static final /* synthetic */ ty7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ty7 EF0;

    static {
        ty7 ty7Var = new ty7("MOBILE", 0);
        ty7 ty7Var2 = new ty7("WIFI", 1);
        ty7 ty7Var3 = new ty7("MOBILE_MMS", 2);
        ty7 ty7Var4 = new ty7("MOBILE_SUPL", 3);
        ty7 ty7Var5 = new ty7("MOBILE_DUN", 4);
        ty7 ty7Var6 = new ty7("MOBILE_HIPRI", 5);
        ty7 ty7Var7 = new ty7("WIMAX", 6);
        ty7 ty7Var8 = new ty7("BLUETOOTH", 7);
        ty7 ty7Var9 = new ty7("DUMMY", 8);
        ty7 ty7Var10 = new ty7("ETHERNET", 9);
        ty7 ty7Var11 = new ty7("MOBILE_FOTA", 10);
        ty7 ty7Var12 = new ty7("MOBILE_IMS", 11);
        ty7 ty7Var13 = new ty7("MOBILE_CBS", 12);
        ty7 ty7Var14 = new ty7("WIFI_P2P", 13);
        ty7 ty7Var15 = new ty7("MOBILE_IA", 14);
        ty7 ty7Var16 = new ty7("MOBILE_EMERGENCY", 15);
        ty7 ty7Var17 = new ty7("PROXY", 16);
        ty7 ty7Var18 = new ty7("VPN", 17);
        ty7 ty7Var19 = new ty7("NONE", 18);
        b = new ty7[]{ty7Var, ty7Var2, ty7Var3, ty7Var4, ty7Var5, ty7Var6, ty7Var7, ty7Var8, ty7Var9, ty7Var10, ty7Var11, ty7Var12, ty7Var13, ty7Var14, ty7Var15, ty7Var16, ty7Var17, ty7Var18, ty7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ty7Var);
        sparseArray.put(1, ty7Var2);
        sparseArray.put(2, ty7Var3);
        sparseArray.put(3, ty7Var4);
        sparseArray.put(4, ty7Var5);
        sparseArray.put(5, ty7Var6);
        sparseArray.put(6, ty7Var7);
        sparseArray.put(7, ty7Var8);
        sparseArray.put(8, ty7Var9);
        sparseArray.put(9, ty7Var10);
        sparseArray.put(10, ty7Var11);
        sparseArray.put(11, ty7Var12);
        sparseArray.put(12, ty7Var13);
        sparseArray.put(13, ty7Var14);
        sparseArray.put(14, ty7Var15);
        sparseArray.put(15, ty7Var16);
        sparseArray.put(16, ty7Var17);
        sparseArray.put(17, ty7Var18);
        sparseArray.put(-1, ty7Var19);
    }

    public static ty7 valueOf(String str) {
        return (ty7) Enum.valueOf(ty7.class, str);
    }

    public static ty7[] values() {
        return (ty7[]) b.clone();
    }
}

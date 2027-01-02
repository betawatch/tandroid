// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mm7 {
    public static final SparseArray a;
    public static final /* synthetic */ mm7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    mm7 EF0;

    static {
        mm7 mm7Var = new mm7("MOBILE", 0);
        mm7 mm7Var2 = new mm7("WIFI", 1);
        mm7 mm7Var3 = new mm7("MOBILE_MMS", 2);
        mm7 mm7Var4 = new mm7("MOBILE_SUPL", 3);
        mm7 mm7Var5 = new mm7("MOBILE_DUN", 4);
        mm7 mm7Var6 = new mm7("MOBILE_HIPRI", 5);
        mm7 mm7Var7 = new mm7("WIMAX", 6);
        mm7 mm7Var8 = new mm7("BLUETOOTH", 7);
        mm7 mm7Var9 = new mm7("DUMMY", 8);
        mm7 mm7Var10 = new mm7("ETHERNET", 9);
        mm7 mm7Var11 = new mm7("MOBILE_FOTA", 10);
        mm7 mm7Var12 = new mm7("MOBILE_IMS", 11);
        mm7 mm7Var13 = new mm7("MOBILE_CBS", 12);
        mm7 mm7Var14 = new mm7("WIFI_P2P", 13);
        mm7 mm7Var15 = new mm7("MOBILE_IA", 14);
        mm7 mm7Var16 = new mm7("MOBILE_EMERGENCY", 15);
        mm7 mm7Var17 = new mm7("PROXY", 16);
        mm7 mm7Var18 = new mm7("VPN", 17);
        mm7 mm7Var19 = new mm7("NONE", 18);
        b = new mm7[]{mm7Var, mm7Var2, mm7Var3, mm7Var4, mm7Var5, mm7Var6, mm7Var7, mm7Var8, mm7Var9, mm7Var10, mm7Var11, mm7Var12, mm7Var13, mm7Var14, mm7Var15, mm7Var16, mm7Var17, mm7Var18, mm7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, mm7Var);
        sparseArray.put(1, mm7Var2);
        sparseArray.put(2, mm7Var3);
        sparseArray.put(3, mm7Var4);
        sparseArray.put(4, mm7Var5);
        sparseArray.put(5, mm7Var6);
        sparseArray.put(6, mm7Var7);
        sparseArray.put(7, mm7Var8);
        sparseArray.put(8, mm7Var9);
        sparseArray.put(9, mm7Var10);
        sparseArray.put(10, mm7Var11);
        sparseArray.put(11, mm7Var12);
        sparseArray.put(12, mm7Var13);
        sparseArray.put(13, mm7Var14);
        sparseArray.put(14, mm7Var15);
        sparseArray.put(15, mm7Var16);
        sparseArray.put(16, mm7Var17);
        sparseArray.put(17, mm7Var18);
        sparseArray.put(-1, mm7Var19);
    }

    public static mm7 valueOf(String str) {
        return (mm7) Enum.valueOf(mm7.class, str);
    }

    public static mm7[] values() {
        return (mm7[]) b.clone();
    }
}

// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ap7 {
    public static final SparseArray a;
    public static final /* synthetic */ ap7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ap7 EF0;

    static {
        ap7 ap7Var = new ap7("MOBILE", 0);
        ap7 ap7Var2 = new ap7("WIFI", 1);
        ap7 ap7Var3 = new ap7("MOBILE_MMS", 2);
        ap7 ap7Var4 = new ap7("MOBILE_SUPL", 3);
        ap7 ap7Var5 = new ap7("MOBILE_DUN", 4);
        ap7 ap7Var6 = new ap7("MOBILE_HIPRI", 5);
        ap7 ap7Var7 = new ap7("WIMAX", 6);
        ap7 ap7Var8 = new ap7("BLUETOOTH", 7);
        ap7 ap7Var9 = new ap7("DUMMY", 8);
        ap7 ap7Var10 = new ap7("ETHERNET", 9);
        ap7 ap7Var11 = new ap7("MOBILE_FOTA", 10);
        ap7 ap7Var12 = new ap7("MOBILE_IMS", 11);
        ap7 ap7Var13 = new ap7("MOBILE_CBS", 12);
        ap7 ap7Var14 = new ap7("WIFI_P2P", 13);
        ap7 ap7Var15 = new ap7("MOBILE_IA", 14);
        ap7 ap7Var16 = new ap7("MOBILE_EMERGENCY", 15);
        ap7 ap7Var17 = new ap7("PROXY", 16);
        ap7 ap7Var18 = new ap7("VPN", 17);
        ap7 ap7Var19 = new ap7("NONE", 18);
        b = new ap7[]{ap7Var, ap7Var2, ap7Var3, ap7Var4, ap7Var5, ap7Var6, ap7Var7, ap7Var8, ap7Var9, ap7Var10, ap7Var11, ap7Var12, ap7Var13, ap7Var14, ap7Var15, ap7Var16, ap7Var17, ap7Var18, ap7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ap7Var);
        sparseArray.put(1, ap7Var2);
        sparseArray.put(2, ap7Var3);
        sparseArray.put(3, ap7Var4);
        sparseArray.put(4, ap7Var5);
        sparseArray.put(5, ap7Var6);
        sparseArray.put(6, ap7Var7);
        sparseArray.put(7, ap7Var8);
        sparseArray.put(8, ap7Var9);
        sparseArray.put(9, ap7Var10);
        sparseArray.put(10, ap7Var11);
        sparseArray.put(11, ap7Var12);
        sparseArray.put(12, ap7Var13);
        sparseArray.put(13, ap7Var14);
        sparseArray.put(14, ap7Var15);
        sparseArray.put(15, ap7Var16);
        sparseArray.put(16, ap7Var17);
        sparseArray.put(17, ap7Var18);
        sparseArray.put(-1, ap7Var19);
    }

    public static ap7 valueOf(String str) {
        return (ap7) Enum.valueOf(ap7.class, str);
    }

    public static ap7[] values() {
        return (ap7[]) b.clone();
    }
}

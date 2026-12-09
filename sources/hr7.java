// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hr7 {
    public static final SparseArray a;
    public static final /* synthetic */ hr7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    hr7 EF0;

    static {
        hr7 hr7Var = new hr7("MOBILE", 0);
        hr7 hr7Var2 = new hr7("WIFI", 1);
        hr7 hr7Var3 = new hr7("MOBILE_MMS", 2);
        hr7 hr7Var4 = new hr7("MOBILE_SUPL", 3);
        hr7 hr7Var5 = new hr7("MOBILE_DUN", 4);
        hr7 hr7Var6 = new hr7("MOBILE_HIPRI", 5);
        hr7 hr7Var7 = new hr7("WIMAX", 6);
        hr7 hr7Var8 = new hr7("BLUETOOTH", 7);
        hr7 hr7Var9 = new hr7("DUMMY", 8);
        hr7 hr7Var10 = new hr7("ETHERNET", 9);
        hr7 hr7Var11 = new hr7("MOBILE_FOTA", 10);
        hr7 hr7Var12 = new hr7("MOBILE_IMS", 11);
        hr7 hr7Var13 = new hr7("MOBILE_CBS", 12);
        hr7 hr7Var14 = new hr7("WIFI_P2P", 13);
        hr7 hr7Var15 = new hr7("MOBILE_IA", 14);
        hr7 hr7Var16 = new hr7("MOBILE_EMERGENCY", 15);
        hr7 hr7Var17 = new hr7("PROXY", 16);
        hr7 hr7Var18 = new hr7("VPN", 17);
        hr7 hr7Var19 = new hr7("NONE", 18);
        b = new hr7[]{hr7Var, hr7Var2, hr7Var3, hr7Var4, hr7Var5, hr7Var6, hr7Var7, hr7Var8, hr7Var9, hr7Var10, hr7Var11, hr7Var12, hr7Var13, hr7Var14, hr7Var15, hr7Var16, hr7Var17, hr7Var18, hr7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, hr7Var);
        sparseArray.put(1, hr7Var2);
        sparseArray.put(2, hr7Var3);
        sparseArray.put(3, hr7Var4);
        sparseArray.put(4, hr7Var5);
        sparseArray.put(5, hr7Var6);
        sparseArray.put(6, hr7Var7);
        sparseArray.put(7, hr7Var8);
        sparseArray.put(8, hr7Var9);
        sparseArray.put(9, hr7Var10);
        sparseArray.put(10, hr7Var11);
        sparseArray.put(11, hr7Var12);
        sparseArray.put(12, hr7Var13);
        sparseArray.put(13, hr7Var14);
        sparseArray.put(14, hr7Var15);
        sparseArray.put(15, hr7Var16);
        sparseArray.put(16, hr7Var17);
        sparseArray.put(17, hr7Var18);
        sparseArray.put(-1, hr7Var19);
    }

    public static hr7 valueOf(String str) {
        return (hr7) Enum.valueOf(hr7.class, str);
    }

    public static hr7[] values() {
        return (hr7[]) b.clone();
    }
}

// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tp7 {
    public static final SparseArray a;
    public static final /* synthetic */ tp7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    tp7 EF0;

    static {
        tp7 tp7Var = new tp7("MOBILE", 0);
        tp7 tp7Var2 = new tp7("WIFI", 1);
        tp7 tp7Var3 = new tp7("MOBILE_MMS", 2);
        tp7 tp7Var4 = new tp7("MOBILE_SUPL", 3);
        tp7 tp7Var5 = new tp7("MOBILE_DUN", 4);
        tp7 tp7Var6 = new tp7("MOBILE_HIPRI", 5);
        tp7 tp7Var7 = new tp7("WIMAX", 6);
        tp7 tp7Var8 = new tp7("BLUETOOTH", 7);
        tp7 tp7Var9 = new tp7("DUMMY", 8);
        tp7 tp7Var10 = new tp7("ETHERNET", 9);
        tp7 tp7Var11 = new tp7("MOBILE_FOTA", 10);
        tp7 tp7Var12 = new tp7("MOBILE_IMS", 11);
        tp7 tp7Var13 = new tp7("MOBILE_CBS", 12);
        tp7 tp7Var14 = new tp7("WIFI_P2P", 13);
        tp7 tp7Var15 = new tp7("MOBILE_IA", 14);
        tp7 tp7Var16 = new tp7("MOBILE_EMERGENCY", 15);
        tp7 tp7Var17 = new tp7("PROXY", 16);
        tp7 tp7Var18 = new tp7("VPN", 17);
        tp7 tp7Var19 = new tp7("NONE", 18);
        b = new tp7[]{tp7Var, tp7Var2, tp7Var3, tp7Var4, tp7Var5, tp7Var6, tp7Var7, tp7Var8, tp7Var9, tp7Var10, tp7Var11, tp7Var12, tp7Var13, tp7Var14, tp7Var15, tp7Var16, tp7Var17, tp7Var18, tp7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, tp7Var);
        sparseArray.put(1, tp7Var2);
        sparseArray.put(2, tp7Var3);
        sparseArray.put(3, tp7Var4);
        sparseArray.put(4, tp7Var5);
        sparseArray.put(5, tp7Var6);
        sparseArray.put(6, tp7Var7);
        sparseArray.put(7, tp7Var8);
        sparseArray.put(8, tp7Var9);
        sparseArray.put(9, tp7Var10);
        sparseArray.put(10, tp7Var11);
        sparseArray.put(11, tp7Var12);
        sparseArray.put(12, tp7Var13);
        sparseArray.put(13, tp7Var14);
        sparseArray.put(14, tp7Var15);
        sparseArray.put(15, tp7Var16);
        sparseArray.put(16, tp7Var17);
        sparseArray.put(17, tp7Var18);
        sparseArray.put(-1, tp7Var19);
    }

    public static tp7 valueOf(String str) {
        return (tp7) Enum.valueOf(tp7.class, str);
    }

    public static tp7[] values() {
        return (tp7[]) b.clone();
    }
}

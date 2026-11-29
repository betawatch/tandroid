// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class no2 {
    public static final no2 a;
    public static final HashMap b;
    public static final /* synthetic */ no2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    no2 EF0;

    static {
        no2 no2Var = new no2("X86_32", 0);
        no2 no2Var2 = new no2("X86_64", 1);
        no2 no2Var3 = new no2("ARM_UNKNOWN", 2);
        no2 no2Var4 = new no2("PPC", 3);
        no2 no2Var5 = new no2("PPC64", 4);
        no2 no2Var6 = new no2("ARMV6", 5);
        no2 no2Var7 = new no2("ARMV7", 6);
        no2 no2Var8 = new no2("UNKNOWN", 7);
        a = no2Var8;
        no2 no2Var9 = new no2("ARMV7S", 8);
        no2 no2Var10 = new no2("ARM64", 9);
        c = new no2[]{no2Var, no2Var2, no2Var3, no2Var4, no2Var5, no2Var6, no2Var7, no2Var8, no2Var9, no2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", no2Var7);
        hashMap.put("armeabi", no2Var6);
        hashMap.put("arm64-v8a", no2Var10);
        hashMap.put("x86", no2Var);
    }

    public static no2 valueOf(String str) {
        return (no2) Enum.valueOf(no2.class, str);
    }

    public static no2[] values() {
        return (no2[]) c.clone();
    }
}

// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pn2 {
    public static final pn2 a;
    public static final HashMap b;
    public static final /* synthetic */ pn2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    pn2 EF0;

    static {
        pn2 pn2Var = new pn2("X86_32", 0);
        pn2 pn2Var2 = new pn2("X86_64", 1);
        pn2 pn2Var3 = new pn2("ARM_UNKNOWN", 2);
        pn2 pn2Var4 = new pn2("PPC", 3);
        pn2 pn2Var5 = new pn2("PPC64", 4);
        pn2 pn2Var6 = new pn2("ARMV6", 5);
        pn2 pn2Var7 = new pn2("ARMV7", 6);
        pn2 pn2Var8 = new pn2("UNKNOWN", 7);
        a = pn2Var8;
        pn2 pn2Var9 = new pn2("ARMV7S", 8);
        pn2 pn2Var10 = new pn2("ARM64", 9);
        c = new pn2[]{pn2Var, pn2Var2, pn2Var3, pn2Var4, pn2Var5, pn2Var6, pn2Var7, pn2Var8, pn2Var9, pn2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", pn2Var7);
        hashMap.put("armeabi", pn2Var6);
        hashMap.put("arm64-v8a", pn2Var10);
        hashMap.put("x86", pn2Var);
    }

    public static pn2 valueOf(String str) {
        return (pn2) Enum.valueOf(pn2.class, str);
    }

    public static pn2[] values() {
        return (pn2[]) c.clone();
    }
}

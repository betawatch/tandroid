// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bp2 {
    public static final bp2 a;
    public static final HashMap b;
    public static final /* synthetic */ bp2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    bp2 EF0;

    static {
        bp2 bp2Var = new bp2("X86_32", 0);
        bp2 bp2Var2 = new bp2("X86_64", 1);
        bp2 bp2Var3 = new bp2("ARM_UNKNOWN", 2);
        bp2 bp2Var4 = new bp2("PPC", 3);
        bp2 bp2Var5 = new bp2("PPC64", 4);
        bp2 bp2Var6 = new bp2("ARMV6", 5);
        bp2 bp2Var7 = new bp2("ARMV7", 6);
        bp2 bp2Var8 = new bp2("UNKNOWN", 7);
        a = bp2Var8;
        bp2 bp2Var9 = new bp2("ARMV7S", 8);
        bp2 bp2Var10 = new bp2("ARM64", 9);
        c = new bp2[]{bp2Var, bp2Var2, bp2Var3, bp2Var4, bp2Var5, bp2Var6, bp2Var7, bp2Var8, bp2Var9, bp2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", bp2Var7);
        hashMap.put("armeabi", bp2Var6);
        hashMap.put("arm64-v8a", bp2Var10);
        hashMap.put("x86", bp2Var);
    }

    public static bp2 valueOf(String str) {
        return (bp2) Enum.valueOf(bp2.class, str);
    }

    public static bp2[] values() {
        return (bp2[]) c.clone();
    }
}

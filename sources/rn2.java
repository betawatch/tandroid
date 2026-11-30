// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rn2 {
    public static final rn2 a;
    public static final HashMap b;
    public static final /* synthetic */ rn2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    rn2 EF0;

    static {
        rn2 rn2Var = new rn2("X86_32", 0);
        rn2 rn2Var2 = new rn2("X86_64", 1);
        rn2 rn2Var3 = new rn2("ARM_UNKNOWN", 2);
        rn2 rn2Var4 = new rn2("PPC", 3);
        rn2 rn2Var5 = new rn2("PPC64", 4);
        rn2 rn2Var6 = new rn2("ARMV6", 5);
        rn2 rn2Var7 = new rn2("ARMV7", 6);
        rn2 rn2Var8 = new rn2("UNKNOWN", 7);
        a = rn2Var8;
        rn2 rn2Var9 = new rn2("ARMV7S", 8);
        rn2 rn2Var10 = new rn2("ARM64", 9);
        c = new rn2[]{rn2Var, rn2Var2, rn2Var3, rn2Var4, rn2Var5, rn2Var6, rn2Var7, rn2Var8, rn2Var9, rn2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", rn2Var7);
        hashMap.put("armeabi", rn2Var6);
        hashMap.put("arm64-v8a", rn2Var10);
        hashMap.put("x86", rn2Var);
    }

    public static rn2 valueOf(String str) {
        return (rn2) Enum.valueOf(rn2.class, str);
    }

    public static rn2[] values() {
        return (rn2[]) c.clone();
    }
}

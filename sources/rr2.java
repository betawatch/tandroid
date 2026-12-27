// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rr2 {
    public static final rr2 a;
    public static final HashMap b;
    public static final /* synthetic */ rr2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    rr2 EF0;

    static {
        rr2 rr2Var = new rr2("X86_32", 0);
        rr2 rr2Var2 = new rr2("X86_64", 1);
        rr2 rr2Var3 = new rr2("ARM_UNKNOWN", 2);
        rr2 rr2Var4 = new rr2("PPC", 3);
        rr2 rr2Var5 = new rr2("PPC64", 4);
        rr2 rr2Var6 = new rr2("ARMV6", 5);
        rr2 rr2Var7 = new rr2("ARMV7", 6);
        rr2 rr2Var8 = new rr2("UNKNOWN", 7);
        a = rr2Var8;
        rr2 rr2Var9 = new rr2("ARMV7S", 8);
        rr2 rr2Var10 = new rr2("ARM64", 9);
        c = new rr2[]{rr2Var, rr2Var2, rr2Var3, rr2Var4, rr2Var5, rr2Var6, rr2Var7, rr2Var8, rr2Var9, rr2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", rr2Var7);
        hashMap.put("armeabi", rr2Var6);
        hashMap.put("arm64-v8a", rr2Var10);
        hashMap.put("x86", rr2Var);
    }

    public static rr2 valueOf(String str) {
        return (rr2) Enum.valueOf(rr2.class, str);
    }

    public static rr2[] values() {
        return (rr2[]) c.clone();
    }
}

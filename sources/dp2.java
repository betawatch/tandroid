// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dp2 {
    public static final dp2 a;
    public static final HashMap b;
    public static final /* synthetic */ dp2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    dp2 EF0;

    static {
        dp2 dp2Var = new dp2("X86_32", 0);
        dp2 dp2Var2 = new dp2("X86_64", 1);
        dp2 dp2Var3 = new dp2("ARM_UNKNOWN", 2);
        dp2 dp2Var4 = new dp2("PPC", 3);
        dp2 dp2Var5 = new dp2("PPC64", 4);
        dp2 dp2Var6 = new dp2("ARMV6", 5);
        dp2 dp2Var7 = new dp2("ARMV7", 6);
        dp2 dp2Var8 = new dp2("UNKNOWN", 7);
        a = dp2Var8;
        dp2 dp2Var9 = new dp2("ARMV7S", 8);
        dp2 dp2Var10 = new dp2("ARM64", 9);
        c = new dp2[]{dp2Var, dp2Var2, dp2Var3, dp2Var4, dp2Var5, dp2Var6, dp2Var7, dp2Var8, dp2Var9, dp2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", dp2Var7);
        hashMap.put("armeabi", dp2Var6);
        hashMap.put("arm64-v8a", dp2Var10);
        hashMap.put("x86", dp2Var);
    }

    public static dp2 valueOf(String str) {
        return (dp2) Enum.valueOf(dp2.class, str);
    }

    public static dp2[] values() {
        return (dp2[]) c.clone();
    }
}

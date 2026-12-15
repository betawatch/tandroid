// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sp2 {
    public static final sp2 a;
    public static final HashMap b;
    public static final /* synthetic */ sp2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    sp2 EF0;

    static {
        sp2 sp2Var = new sp2("X86_32", 0);
        sp2 sp2Var2 = new sp2("X86_64", 1);
        sp2 sp2Var3 = new sp2("ARM_UNKNOWN", 2);
        sp2 sp2Var4 = new sp2("PPC", 3);
        sp2 sp2Var5 = new sp2("PPC64", 4);
        sp2 sp2Var6 = new sp2("ARMV6", 5);
        sp2 sp2Var7 = new sp2("ARMV7", 6);
        sp2 sp2Var8 = new sp2("UNKNOWN", 7);
        a = sp2Var8;
        sp2 sp2Var9 = new sp2("ARMV7S", 8);
        sp2 sp2Var10 = new sp2("ARM64", 9);
        c = new sp2[]{sp2Var, sp2Var2, sp2Var3, sp2Var4, sp2Var5, sp2Var6, sp2Var7, sp2Var8, sp2Var9, sp2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", sp2Var7);
        hashMap.put("armeabi", sp2Var6);
        hashMap.put("arm64-v8a", sp2Var10);
        hashMap.put("x86", sp2Var);
    }

    public static sp2 valueOf(String str) {
        return (sp2) Enum.valueOf(sp2.class, str);
    }

    public static sp2[] values() {
        return (sp2[]) c.clone();
    }
}

// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qn2 {
    public static final qn2 a;
    public static final HashMap b;
    public static final /* synthetic */ qn2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    qn2 EF0;

    static {
        qn2 qn2Var = new qn2("X86_32", 0);
        qn2 qn2Var2 = new qn2("X86_64", 1);
        qn2 qn2Var3 = new qn2("ARM_UNKNOWN", 2);
        qn2 qn2Var4 = new qn2("PPC", 3);
        qn2 qn2Var5 = new qn2("PPC64", 4);
        qn2 qn2Var6 = new qn2("ARMV6", 5);
        qn2 qn2Var7 = new qn2("ARMV7", 6);
        qn2 qn2Var8 = new qn2("UNKNOWN", 7);
        a = qn2Var8;
        qn2 qn2Var9 = new qn2("ARMV7S", 8);
        qn2 qn2Var10 = new qn2("ARM64", 9);
        c = new qn2[]{qn2Var, qn2Var2, qn2Var3, qn2Var4, qn2Var5, qn2Var6, qn2Var7, qn2Var8, qn2Var9, qn2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", qn2Var7);
        hashMap.put("armeabi", qn2Var6);
        hashMap.put("arm64-v8a", qn2Var10);
        hashMap.put("x86", qn2Var);
    }

    public static qn2 valueOf(String str) {
        return (qn2) Enum.valueOf(qn2.class, str);
    }

    public static qn2[] values() {
        return (qn2[]) c.clone();
    }
}

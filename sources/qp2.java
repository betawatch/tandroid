// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qp2 {
    public static final qp2 a;
    public static final HashMap b;
    public static final /* synthetic */ qp2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    qp2 EF0;

    static {
        qp2 qp2Var = new qp2("X86_32", 0);
        qp2 qp2Var2 = new qp2("X86_64", 1);
        qp2 qp2Var3 = new qp2("ARM_UNKNOWN", 2);
        qp2 qp2Var4 = new qp2("PPC", 3);
        qp2 qp2Var5 = new qp2("PPC64", 4);
        qp2 qp2Var6 = new qp2("ARMV6", 5);
        qp2 qp2Var7 = new qp2("ARMV7", 6);
        qp2 qp2Var8 = new qp2("UNKNOWN", 7);
        a = qp2Var8;
        qp2 qp2Var9 = new qp2("ARMV7S", 8);
        qp2 qp2Var10 = new qp2("ARM64", 9);
        c = new qp2[]{qp2Var, qp2Var2, qp2Var3, qp2Var4, qp2Var5, qp2Var6, qp2Var7, qp2Var8, qp2Var9, qp2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", qp2Var7);
        hashMap.put("armeabi", qp2Var6);
        hashMap.put("arm64-v8a", qp2Var10);
        hashMap.put("x86", qp2Var);
    }

    public static qp2 valueOf(String str) {
        return (qp2) Enum.valueOf(qp2.class, str);
    }

    public static qp2[] values() {
        return (qp2[]) c.clone();
    }
}

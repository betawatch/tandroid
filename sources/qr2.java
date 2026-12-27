// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qr2 {
    public static final qr2 a;
    public static final HashMap b;
    public static final /* synthetic */ qr2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    qr2 EF0;

    static {
        qr2 qr2Var = new qr2("X86_32", 0);
        qr2 qr2Var2 = new qr2("X86_64", 1);
        qr2 qr2Var3 = new qr2("ARM_UNKNOWN", 2);
        qr2 qr2Var4 = new qr2("PPC", 3);
        qr2 qr2Var5 = new qr2("PPC64", 4);
        qr2 qr2Var6 = new qr2("ARMV6", 5);
        qr2 qr2Var7 = new qr2("ARMV7", 6);
        qr2 qr2Var8 = new qr2("UNKNOWN", 7);
        a = qr2Var8;
        qr2 qr2Var9 = new qr2("ARMV7S", 8);
        qr2 qr2Var10 = new qr2("ARM64", 9);
        c = new qr2[]{qr2Var, qr2Var2, qr2Var3, qr2Var4, qr2Var5, qr2Var6, qr2Var7, qr2Var8, qr2Var9, qr2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", qr2Var7);
        hashMap.put("armeabi", qr2Var6);
        hashMap.put("arm64-v8a", qr2Var10);
        hashMap.put("x86", qr2Var);
    }

    public static qr2 valueOf(String str) {
        return (qr2) Enum.valueOf(qr2.class, str);
    }

    public static qr2[] values() {
        return (qr2[]) c.clone();
    }
}

// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gp2 {
    public static final gp2 a;
    public static final HashMap b;
    public static final /* synthetic */ gp2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    gp2 EF0;

    static {
        gp2 gp2Var = new gp2("X86_32", 0);
        gp2 gp2Var2 = new gp2("X86_64", 1);
        gp2 gp2Var3 = new gp2("ARM_UNKNOWN", 2);
        gp2 gp2Var4 = new gp2("PPC", 3);
        gp2 gp2Var5 = new gp2("PPC64", 4);
        gp2 gp2Var6 = new gp2("ARMV6", 5);
        gp2 gp2Var7 = new gp2("ARMV7", 6);
        gp2 gp2Var8 = new gp2("UNKNOWN", 7);
        a = gp2Var8;
        gp2 gp2Var9 = new gp2("ARMV7S", 8);
        gp2 gp2Var10 = new gp2("ARM64", 9);
        c = new gp2[]{gp2Var, gp2Var2, gp2Var3, gp2Var4, gp2Var5, gp2Var6, gp2Var7, gp2Var8, gp2Var9, gp2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", gp2Var7);
        hashMap.put("armeabi", gp2Var6);
        hashMap.put("arm64-v8a", gp2Var10);
        hashMap.put("x86", gp2Var);
    }

    public static gp2 valueOf(String str) {
        return (gp2) Enum.valueOf(gp2.class, str);
    }

    public static gp2[] values() {
        return (gp2[]) c.clone();
    }
}

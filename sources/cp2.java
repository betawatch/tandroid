// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cp2 {
    public static final cp2 a;
    public static final HashMap b;
    public static final /* synthetic */ cp2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    cp2 EF0;

    static {
        cp2 cp2Var = new cp2("X86_32", 0);
        cp2 cp2Var2 = new cp2("X86_64", 1);
        cp2 cp2Var3 = new cp2("ARM_UNKNOWN", 2);
        cp2 cp2Var4 = new cp2("PPC", 3);
        cp2 cp2Var5 = new cp2("PPC64", 4);
        cp2 cp2Var6 = new cp2("ARMV6", 5);
        cp2 cp2Var7 = new cp2("ARMV7", 6);
        cp2 cp2Var8 = new cp2("UNKNOWN", 7);
        a = cp2Var8;
        cp2 cp2Var9 = new cp2("ARMV7S", 8);
        cp2 cp2Var10 = new cp2("ARM64", 9);
        c = new cp2[]{cp2Var, cp2Var2, cp2Var3, cp2Var4, cp2Var5, cp2Var6, cp2Var7, cp2Var8, cp2Var9, cp2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", cp2Var7);
        hashMap.put("armeabi", cp2Var6);
        hashMap.put("arm64-v8a", cp2Var10);
        hashMap.put("x86", cp2Var);
    }

    public static cp2 valueOf(String str) {
        return (cp2) Enum.valueOf(cp2.class, str);
    }

    public static cp2[] values() {
        return (cp2[]) c.clone();
    }
}

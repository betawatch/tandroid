// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jo2 {
    public static final jo2 a;
    public static final HashMap b;
    public static final /* synthetic */ jo2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    jo2 EF0;

    static {
        jo2 jo2Var = new jo2("X86_32", 0);
        jo2 jo2Var2 = new jo2("X86_64", 1);
        jo2 jo2Var3 = new jo2("ARM_UNKNOWN", 2);
        jo2 jo2Var4 = new jo2("PPC", 3);
        jo2 jo2Var5 = new jo2("PPC64", 4);
        jo2 jo2Var6 = new jo2("ARMV6", 5);
        jo2 jo2Var7 = new jo2("ARMV7", 6);
        jo2 jo2Var8 = new jo2("UNKNOWN", 7);
        a = jo2Var8;
        jo2 jo2Var9 = new jo2("ARMV7S", 8);
        jo2 jo2Var10 = new jo2("ARM64", 9);
        c = new jo2[]{jo2Var, jo2Var2, jo2Var3, jo2Var4, jo2Var5, jo2Var6, jo2Var7, jo2Var8, jo2Var9, jo2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", jo2Var7);
        hashMap.put("armeabi", jo2Var6);
        hashMap.put("arm64-v8a", jo2Var10);
        hashMap.put("x86", jo2Var);
    }

    public static jo2 valueOf(String str) {
        return (jo2) Enum.valueOf(jo2.class, str);
    }

    public static jo2[] values() {
        return (jo2[]) c.clone();
    }
}

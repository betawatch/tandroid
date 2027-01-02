// default package

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tm2 {
    public static final tm2 a;
    public static final HashMap b;
    public static final /* synthetic */ tm2[] c;

    /* JADX INFO: Fake field, exist only in values array */
    tm2 EF0;

    static {
        tm2 tm2Var = new tm2("X86_32", 0);
        tm2 tm2Var2 = new tm2("X86_64", 1);
        tm2 tm2Var3 = new tm2("ARM_UNKNOWN", 2);
        tm2 tm2Var4 = new tm2("PPC", 3);
        tm2 tm2Var5 = new tm2("PPC64", 4);
        tm2 tm2Var6 = new tm2("ARMV6", 5);
        tm2 tm2Var7 = new tm2("ARMV7", 6);
        tm2 tm2Var8 = new tm2("UNKNOWN", 7);
        a = tm2Var8;
        tm2 tm2Var9 = new tm2("ARMV7S", 8);
        tm2 tm2Var10 = new tm2("ARM64", 9);
        c = new tm2[]{tm2Var, tm2Var2, tm2Var3, tm2Var4, tm2Var5, tm2Var6, tm2Var7, tm2Var8, tm2Var9, tm2Var10};
        HashMap hashMap = new HashMap(4);
        b = hashMap;
        hashMap.put("armeabi-v7a", tm2Var7);
        hashMap.put("armeabi", tm2Var6);
        hashMap.put("arm64-v8a", tm2Var10);
        hashMap.put("x86", tm2Var);
    }

    public static tm2 valueOf(String str) {
        return (tm2) Enum.valueOf(tm2.class, str);
    }

    public static tm2[] values() {
        return (tm2[]) c.clone();
    }
}

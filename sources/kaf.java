// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kaf {
    public static final kaf a;
    public static final kaf b;
    public static final kaf c;
    public static final kaf d;
    public static final kaf e;
    public static final kaf f;
    public static final kaf h;
    public static final kaf n;
    public static final kaf r;
    public static final /* synthetic */ kaf[] s;

    static {
        kaf kafVar = new kaf("INT", 0);
        a = kafVar;
        kaf kafVar2 = new kaf("LONG", 1);
        b = kafVar2;
        kaf kafVar3 = new kaf("FLOAT", 2);
        c = kafVar3;
        kaf kafVar4 = new kaf("DOUBLE", 3);
        d = kafVar4;
        kaf kafVar5 = new kaf("BOOLEAN", 4);
        e = kafVar5;
        kaf kafVar6 = new kaf("STRING", 5);
        f = kafVar6;
        k81 k81Var = k81.c;
        kaf kafVar7 = new kaf("BYTE_STRING", 6);
        h = kafVar7;
        kaf kafVar8 = new kaf("ENUM", 7);
        n = kafVar8;
        kaf kafVar9 = new kaf("MESSAGE", 8);
        r = kafVar9;
        s = new kaf[]{kafVar, kafVar2, kafVar3, kafVar4, kafVar5, kafVar6, kafVar7, kafVar8, kafVar9};
    }

    public static kaf valueOf(String str) {
        return (kaf) Enum.valueOf(kaf.class, str);
    }

    public static kaf[] values() {
        return (kaf[]) s.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class u8d {
    public static final u8d a;
    public static final u8d b;
    public static final u8d c;
    public static final u8d d;
    public static final u8d e;
    public static final u8d f;
    public static final u8d h;
    public static final u8d n;
    public static final u8d r;
    public static final /* synthetic */ u8d[] s;

    static {
        u8d u8dVar = new u8d("INT", 0);
        a = u8dVar;
        u8d u8dVar2 = new u8d("LONG", 1);
        b = u8dVar2;
        u8d u8dVar3 = new u8d("FLOAT", 2);
        c = u8dVar3;
        u8d u8dVar4 = new u8d("DOUBLE", 3);
        d = u8dVar4;
        u8d u8dVar5 = new u8d("BOOLEAN", 4);
        e = u8dVar5;
        u8d u8dVar6 = new u8d("STRING", 5);
        f = u8dVar6;
        z51 z51Var = z51.c;
        u8d u8dVar7 = new u8d("BYTE_STRING", 6);
        h = u8dVar7;
        u8d u8dVar8 = new u8d("ENUM", 7);
        n = u8dVar8;
        u8d u8dVar9 = new u8d("MESSAGE", 8);
        r = u8dVar9;
        s = new u8d[]{u8dVar, u8dVar2, u8dVar3, u8dVar4, u8dVar5, u8dVar6, u8dVar7, u8dVar8, u8dVar9};
    }

    public static u8d valueOf(String str) {
        return (u8d) Enum.valueOf(u8d.class, str);
    }

    public static u8d[] values() {
        return (u8d[]) s.clone();
    }
}

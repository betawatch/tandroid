// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class u9d {
    public static final u9d a;
    public static final u9d b;
    public static final u9d c;
    public static final u9d d;
    public static final u9d e;
    public static final u9d f;
    public static final u9d h;
    public static final u9d n;
    public static final u9d r;
    public static final /* synthetic */ u9d[] s;

    static {
        u9d u9dVar = new u9d("INT", 0);
        a = u9dVar;
        u9d u9dVar2 = new u9d("LONG", 1);
        b = u9dVar2;
        u9d u9dVar3 = new u9d("FLOAT", 2);
        c = u9dVar3;
        u9d u9dVar4 = new u9d("DOUBLE", 3);
        d = u9dVar4;
        u9d u9dVar5 = new u9d("BOOLEAN", 4);
        e = u9dVar5;
        u9d u9dVar6 = new u9d("STRING", 5);
        f = u9dVar6;
        l61 l61Var = l61.c;
        u9d u9dVar7 = new u9d("BYTE_STRING", 6);
        h = u9dVar7;
        u9d u9dVar8 = new u9d("ENUM", 7);
        n = u9dVar8;
        u9d u9dVar9 = new u9d("MESSAGE", 8);
        r = u9dVar9;
        s = new u9d[]{u9dVar, u9dVar2, u9dVar3, u9dVar4, u9dVar5, u9dVar6, u9dVar7, u9dVar8, u9dVar9};
    }

    public static u9d valueOf(String str) {
        return (u9d) Enum.valueOf(u9d.class, str);
    }

    public static u9d[] values() {
        return (u9d[]) s.clone();
    }
}

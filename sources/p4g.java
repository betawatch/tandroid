// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p4g {
    public static final p4g a;
    public static final p4g b;
    public static final p4g c;
    public static final p4g d;
    public static final p4g e;
    public static final p4g f;
    public static final p4g h;
    public static final p4g n;
    public static final p4g r;
    public static final /* synthetic */ p4g[] s;

    static {
        p4g p4gVar = new p4g("INT", 0);
        a = p4gVar;
        p4g p4gVar2 = new p4g("LONG", 1);
        b = p4gVar2;
        p4g p4gVar3 = new p4g("FLOAT", 2);
        c = p4gVar3;
        p4g p4gVar4 = new p4g("DOUBLE", 3);
        d = p4gVar4;
        p4g p4gVar5 = new p4g("BOOLEAN", 4);
        e = p4gVar5;
        p4g p4gVar6 = new p4g("STRING", 5);
        f = p4gVar6;
        h71 h71Var = h71.c;
        p4g p4gVar7 = new p4g("BYTE_STRING", 6);
        h = p4gVar7;
        p4g p4gVar8 = new p4g("ENUM", 7);
        n = p4gVar8;
        p4g p4gVar9 = new p4g("MESSAGE", 8);
        r = p4gVar9;
        s = new p4g[]{p4gVar, p4gVar2, p4gVar3, p4gVar4, p4gVar5, p4gVar6, p4gVar7, p4gVar8, p4gVar9};
    }

    public static p4g valueOf(String str) {
        return (p4g) Enum.valueOf(p4g.class, str);
    }

    public static p4g[] values() {
        return (p4g[]) s.clone();
    }
}

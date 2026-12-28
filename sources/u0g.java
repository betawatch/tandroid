// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u0g {
    public static final u0g a;
    public static final u0g b;
    public static final u0g c;
    public static final u0g d;
    public static final u0g e;
    public static final u0g f;
    public static final u0g h;
    public static final u0g n;
    public static final u0g r;
    public static final /* synthetic */ u0g[] s;

    static {
        u0g u0gVar = new u0g("INT", 0);
        a = u0gVar;
        u0g u0gVar2 = new u0g("LONG", 1);
        b = u0gVar2;
        u0g u0gVar3 = new u0g("FLOAT", 2);
        c = u0gVar3;
        u0g u0gVar4 = new u0g("DOUBLE", 3);
        d = u0gVar4;
        u0g u0gVar5 = new u0g("BOOLEAN", 4);
        e = u0gVar5;
        u0g u0gVar6 = new u0g("STRING", 5);
        f = u0gVar6;
        g71 g71Var = g71.c;
        u0g u0gVar7 = new u0g("BYTE_STRING", 6);
        h = u0gVar7;
        u0g u0gVar8 = new u0g("ENUM", 7);
        n = u0gVar8;
        u0g u0gVar9 = new u0g("MESSAGE", 8);
        r = u0gVar9;
        s = new u0g[]{u0gVar, u0gVar2, u0gVar3, u0gVar4, u0gVar5, u0gVar6, u0gVar7, u0gVar8, u0gVar9};
    }

    public static u0g valueOf(String str) {
        return (u0g) Enum.valueOf(u0g.class, str);
    }

    public static u0g[] values() {
        return (u0g[]) s.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d1g {
    public static final d1g c;
    public static final d1g d;
    public static final d1g e;
    public static final d1g f;
    public static final /* synthetic */ d1g[] h;
    public static final /* synthetic */ p74 n;
    public final char a;
    public final char b;

    static {
        d1g d1gVar = new d1g("OBJ", 0, '{', '}');
        c = d1gVar;
        d1g d1gVar2 = new d1g("LIST", 1, '[', ']');
        d = d1gVar2;
        d1g d1gVar3 = new d1g("MAP", 2, '{', '}');
        e = d1gVar3;
        d1g d1gVar4 = new d1g("POLY_OBJ", 3, '[', ']');
        f = d1gVar4;
        d1g[] d1gVarArr = {d1gVar, d1gVar2, d1gVar3, d1gVar4};
        h = d1gVarArr;
        n = new p74(d1gVarArr);
    }

    public d1g(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static d1g valueOf(String str) {
        return (d1g) Enum.valueOf(d1g.class, str);
    }

    public static d1g[] values() {
        return (d1g[]) h.clone();
    }
}

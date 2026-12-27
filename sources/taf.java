// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class taf {
    public static final taf c;
    public static final taf d;
    public static final taf e;
    public static final taf f;
    public static final /* synthetic */ taf[] h;
    public static final /* synthetic */ fb4 n;
    public final char a;
    public final char b;

    static {
        taf tafVar = new taf("OBJ", 0, '{', '}');
        c = tafVar;
        taf tafVar2 = new taf("LIST", 1, '[', ']');
        d = tafVar2;
        taf tafVar3 = new taf("MAP", 2, '{', '}');
        e = tafVar3;
        taf tafVar4 = new taf("POLY_OBJ", 3, '[', ']');
        f = tafVar4;
        taf[] tafVarArr = {tafVar, tafVar2, tafVar3, tafVar4};
        h = tafVarArr;
        n = new fb4(tafVarArr);
    }

    public taf(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static taf valueOf(String str) {
        return (taf) Enum.valueOf(taf.class, str);
    }

    public static taf[] values() {
        return (taf[]) h.clone();
    }
}

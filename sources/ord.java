// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ord {
    public static final ord c;
    public static final ord d;
    public static final ord e;
    public static final ord f;
    public static final /* synthetic */ ord[] h;
    public static final /* synthetic */ lb4 n;
    public final char a;
    public final char b;

    static {
        ord ordVar = new ord("OBJ", 0, '{', '}');
        c = ordVar;
        ord ordVar2 = new ord("LIST", 1, '[', ']');
        d = ordVar2;
        ord ordVar3 = new ord("MAP", 2, '{', '}');
        e = ordVar3;
        ord ordVar4 = new ord("POLY_OBJ", 3, '[', ']');
        f = ordVar4;
        ord[] ordVarArr = {ordVar, ordVar2, ordVar3, ordVar4};
        h = ordVarArr;
        n = new lb4(ordVarArr);
    }

    public ord(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static ord valueOf(String str) {
        return (ord) Enum.valueOf(ord.class, str);
    }

    public static ord[] values() {
        return (ord[]) h.clone();
    }
}

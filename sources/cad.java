// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cad {
    public static final cad c;
    public static final cad d;
    public static final cad e;
    public static final cad f;
    public static final /* synthetic */ cad[] h;
    public static final /* synthetic */ l64 n;
    public final char a;
    public final char b;

    static {
        cad cadVar = new cad("OBJ", 0, '{', '}');
        c = cadVar;
        cad cadVar2 = new cad("LIST", 1, '[', ']');
        d = cadVar2;
        cad cadVar3 = new cad("MAP", 2, '{', '}');
        e = cadVar3;
        cad cadVar4 = new cad("POLY_OBJ", 3, '[', ']');
        f = cadVar4;
        cad[] cadVarArr = {cadVar, cadVar2, cadVar3, cadVar4};
        h = cadVarArr;
        n = new l64(cadVarArr);
    }

    public cad(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static cad valueOf(String str) {
        return (cad) Enum.valueOf(cad.class, str);
    }

    public static cad[] values() {
        return (cad[]) h.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a8d {
    public static final a8d c;
    public static final a8d d;
    public static final a8d e;
    public static final a8d f;
    public static final /* synthetic */ a8d[] h;
    public static final /* synthetic */ v44 n;
    public final char a;
    public final char b;

    static {
        a8d a8dVar = new a8d("OBJ", 0, '{', '}');
        c = a8dVar;
        a8d a8dVar2 = new a8d("LIST", 1, '[', ']');
        d = a8dVar2;
        a8d a8dVar3 = new a8d("MAP", 2, '{', '}');
        e = a8dVar3;
        a8d a8dVar4 = new a8d("POLY_OBJ", 3, '[', ']');
        f = a8dVar4;
        a8d[] a8dVarArr = {a8dVar, a8dVar2, a8dVar3, a8dVar4};
        h = a8dVarArr;
        n = new v44(a8dVarArr);
    }

    public a8d(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static a8d valueOf(String str) {
        return (a8d) Enum.valueOf(a8d.class, str);
    }

    public static a8d[] values() {
        return (a8d[]) h.clone();
    }
}

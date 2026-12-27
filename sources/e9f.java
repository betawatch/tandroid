// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e9f {
    public static final e9f c;
    public static final e9f d;
    public static final e9f e;
    public static final e9f f;
    public static final /* synthetic */ e9f[] h;
    public static final /* synthetic */ eb4 n;
    public final char a;
    public final char b;

    static {
        e9f e9fVar = new e9f("OBJ", 0, '{', '}');
        c = e9fVar;
        e9f e9fVar2 = new e9f("LIST", 1, '[', ']');
        d = e9fVar2;
        e9f e9fVar3 = new e9f("MAP", 2, '{', '}');
        e = e9fVar3;
        e9f e9fVar4 = new e9f("POLY_OBJ", 3, '[', ']');
        f = e9fVar4;
        e9f[] e9fVarArr = {e9fVar, e9fVar2, e9fVar3, e9fVar4};
        h = e9fVarArr;
        n = new eb4(e9fVarArr);
    }

    public e9f(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static e9f valueOf(String str) {
        return (e9f) Enum.valueOf(e9f.class, str);
    }

    public static e9f[] values() {
        return (e9f[]) h.clone();
    }
}

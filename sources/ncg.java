// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ncg {
    public static final ncg c;
    public static final ncg d;
    public static final ncg e;
    public static final ncg f;
    public static final /* synthetic */ ncg[] h;
    public static final /* synthetic */ r54 n;
    public final char a;
    public final char b;

    static {
        ncg ncgVar = new ncg("OBJ", 0, '{', '}');
        c = ncgVar;
        ncg ncgVar2 = new ncg("LIST", 1, '[', ']');
        d = ncgVar2;
        ncg ncgVar3 = new ncg("MAP", 2, '{', '}');
        e = ncgVar3;
        ncg ncgVar4 = new ncg("POLY_OBJ", 3, '[', ']');
        f = ncgVar4;
        ncg[] ncgVarArr = {ncgVar, ncgVar2, ncgVar3, ncgVar4};
        h = ncgVarArr;
        n = new r54(ncgVarArr);
    }

    public ncg(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static ncg valueOf(String str) {
        return (ncg) Enum.valueOf(ncg.class, str);
    }

    public static ncg[] values() {
        return (ncg[]) h.clone();
    }
}

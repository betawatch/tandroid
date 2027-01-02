// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kcg {
    public static final kcg c;
    public static final kcg d;
    public static final kcg e;
    public static final kcg f;
    public static final /* synthetic */ kcg[] h;
    public static final /* synthetic */ a44 n;
    public final char a;
    public final char b;

    static {
        kcg kcgVar = new kcg("OBJ", 0, '{', '}');
        c = kcgVar;
        kcg kcgVar2 = new kcg("LIST", 1, '[', ']');
        d = kcgVar2;
        kcg kcgVar3 = new kcg("MAP", 2, '{', '}');
        e = kcgVar3;
        kcg kcgVar4 = new kcg("POLY_OBJ", 3, '[', ']');
        f = kcgVar4;
        kcg[] kcgVarArr = {kcgVar, kcgVar2, kcgVar3, kcgVar4};
        h = kcgVarArr;
        n = new a44(kcgVarArr);
    }

    public kcg(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static kcg valueOf(String str) {
        return (kcg) Enum.valueOf(kcg.class, str);
    }

    public static kcg[] values() {
        return (kcg[]) h.clone();
    }
}

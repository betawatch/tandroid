// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bcg {
    public static final bcg a;
    public static final bcg b;
    public static final bcg c;
    public static final bcg d;
    public static final bcg e;
    public static final bcg f;
    public static final bcg h;
    public static final bcg n;
    public static final bcg r;
    public static final /* synthetic */ bcg[] s;

    static {
        bcg bcgVar = new bcg("INT", 0);
        a = bcgVar;
        bcg bcgVar2 = new bcg("LONG", 1);
        b = bcgVar2;
        bcg bcgVar3 = new bcg("FLOAT", 2);
        c = bcgVar3;
        bcg bcgVar4 = new bcg("DOUBLE", 3);
        d = bcgVar4;
        bcg bcgVar5 = new bcg("BOOLEAN", 4);
        e = bcgVar5;
        bcg bcgVar6 = new bcg("STRING", 5);
        f = bcgVar6;
        p61 p61Var = p61.c;
        bcg bcgVar7 = new bcg("BYTE_STRING", 6);
        h = bcgVar7;
        bcg bcgVar8 = new bcg("ENUM", 7);
        n = bcgVar8;
        bcg bcgVar9 = new bcg("MESSAGE", 8);
        r = bcgVar9;
        s = new bcg[]{bcgVar, bcgVar2, bcgVar3, bcgVar4, bcgVar5, bcgVar6, bcgVar7, bcgVar8, bcgVar9};
    }

    public static bcg valueOf(String str) {
        return (bcg) Enum.valueOf(bcg.class, str);
    }

    public static bcg[] values() {
        return (bcg[]) s.clone();
    }
}

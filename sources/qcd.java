// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qcd {
    public static final qcd c;
    public static final qcd d;
    public static final qcd e;
    public static final qcd f;
    public static final /* synthetic */ qcd[] h;
    public static final /* synthetic */ t64 n;
    public final char a;
    public final char b;

    static {
        qcd qcdVar = new qcd("OBJ", 0, '{', '}');
        c = qcdVar;
        qcd qcdVar2 = new qcd("LIST", 1, '[', ']');
        d = qcdVar2;
        qcd qcdVar3 = new qcd("MAP", 2, '{', '}');
        e = qcdVar3;
        qcd qcdVar4 = new qcd("POLY_OBJ", 3, '[', ']');
        f = qcdVar4;
        qcd[] qcdVarArr = {qcdVar, qcdVar2, qcdVar3, qcdVar4};
        h = qcdVarArr;
        n = new t64(qcdVarArr);
    }

    public qcd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static qcd valueOf(String str) {
        return (qcd) Enum.valueOf(qcd.class, str);
    }

    public static qcd[] values() {
        return (qcd[]) h.clone();
    }
}

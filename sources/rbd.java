// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rbd {
    public static final rbd c;
    public static final rbd d;
    public static final rbd e;
    public static final rbd f;
    public static final /* synthetic */ rbd[] h;
    public static final /* synthetic */ l64 n;
    public final char a;
    public final char b;

    static {
        rbd rbdVar = new rbd("OBJ", 0, '{', '}');
        c = rbdVar;
        rbd rbdVar2 = new rbd("LIST", 1, '[', ']');
        d = rbdVar2;
        rbd rbdVar3 = new rbd("MAP", 2, '{', '}');
        e = rbdVar3;
        rbd rbdVar4 = new rbd("POLY_OBJ", 3, '[', ']');
        f = rbdVar4;
        rbd[] rbdVarArr = {rbdVar, rbdVar2, rbdVar3, rbdVar4};
        h = rbdVarArr;
        n = new l64(rbdVarArr);
    }

    public rbd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static rbd valueOf(String str) {
        return (rbd) Enum.valueOf(rbd.class, str);
    }

    public static rbd[] values() {
        return (rbd[]) h.clone();
    }
}

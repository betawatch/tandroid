// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dad {
    public static final dad c;
    public static final dad d;
    public static final dad e;
    public static final dad f;
    public static final /* synthetic */ dad[] h;
    public static final /* synthetic */ l64 n;
    public final char a;
    public final char b;

    static {
        dad dadVar = new dad("OBJ", 0, '{', '}');
        c = dadVar;
        dad dadVar2 = new dad("LIST", 1, '[', ']');
        d = dadVar2;
        dad dadVar3 = new dad("MAP", 2, '{', '}');
        e = dadVar3;
        dad dadVar4 = new dad("POLY_OBJ", 3, '[', ']');
        f = dadVar4;
        dad[] dadVarArr = {dadVar, dadVar2, dadVar3, dadVar4};
        h = dadVarArr;
        n = new l64(dadVarArr);
    }

    public dad(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static dad valueOf(String str) {
        return (dad) Enum.valueOf(dad.class, str);
    }

    public static dad[] values() {
        return (dad[]) h.clone();
    }
}

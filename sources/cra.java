// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cra {
    public static final cra a;
    public static final cra b;
    public static final /* synthetic */ cra[] c;

    static {
        cra craVar = new cra("ICON", 0);
        a = craVar;
        cra craVar2 = new cra("TEXT", 1);
        b = craVar2;
        c = new cra[]{craVar, craVar2};
    }

    public static cra valueOf(String str) {
        return (cra) Enum.valueOf(cra.class, str);
    }

    public static cra[] values() {
        return (cra[]) c.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dra {
    public static final dra a;
    public static final dra b;
    public static final /* synthetic */ dra[] c;

    static {
        dra draVar = new dra("GLASS", 0);
        a = draVar;
        dra draVar2 = new dra("ACCENT", 1);
        b = draVar2;
        c = new dra[]{draVar, draVar2};
    }

    public static dra valueOf(String str) {
        return (dra) Enum.valueOf(dra.class, str);
    }

    public static dra[] values() {
        return (dra[]) c.clone();
    }
}

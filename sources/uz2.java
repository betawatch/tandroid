// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class uz2 {
    public static final uz2 a;
    public static final uz2 b;
    public static final /* synthetic */ uz2[] c;

    static {
        uz2 uz2Var = new uz2("DEFAULT", 0);
        a = uz2Var;
        uz2 uz2Var2 = new uz2("LAZY", 1);
        uz2 uz2Var3 = new uz2("ATOMIC", 2);
        b = uz2Var3;
        c = new uz2[]{uz2Var, uz2Var2, uz2Var3, new uz2("UNDISPATCHED", 3)};
    }

    public static uz2 valueOf(String str) {
        return (uz2) Enum.valueOf(uz2.class, str);
    }

    public static uz2[] values() {
        return (uz2[]) c.clone();
    }
}

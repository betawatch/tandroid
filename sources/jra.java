// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jra {
    public static final jra a;
    public static final jra b;
    public static final /* synthetic */ jra[] c;

    static {
        jra jraVar = new jra("GENERAL", 0);
        a = jraVar;
        jra jraVar2 = new jra("FALLBACK", 1);
        b = jraVar2;
        c = new jra[]{jraVar, jraVar2};
    }

    public static jra valueOf(String str) {
        return (jra) Enum.valueOf(jra.class, str);
    }

    public static jra[] values() {
        return (jra[]) c.clone();
    }
}

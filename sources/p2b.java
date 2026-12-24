// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p2b {
    public static final p2b a;
    public static final p2b b;
    public static final /* synthetic */ p2b[] c;

    static {
        p2b p2bVar = new p2b("GENERAL", 0);
        a = p2bVar;
        p2b p2bVar2 = new p2b("FALLBACK", 1);
        b = p2bVar2;
        c = new p2b[]{p2bVar, p2bVar2};
    }

    public static p2b valueOf(String str) {
        return (p2b) Enum.valueOf(p2b.class, str);
    }

    public static p2b[] values() {
        return (p2b[]) c.clone();
    }
}

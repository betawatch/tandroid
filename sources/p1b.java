// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p1b {
    public static final p1b a;
    public static final p1b b;
    public static final /* synthetic */ p1b[] c;

    static {
        p1b p1bVar = new p1b("GENERAL", 0);
        a = p1bVar;
        p1b p1bVar2 = new p1b("FALLBACK", 1);
        b = p1bVar2;
        c = new p1b[]{p1bVar, p1bVar2};
    }

    public static p1b valueOf(String str) {
        return (p1b) Enum.valueOf(p1b.class, str);
    }

    public static p1b[] values() {
        return (p1b[]) c.clone();
    }
}

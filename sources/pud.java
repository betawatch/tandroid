// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pud {
    public static final pud a;
    public static final /* synthetic */ pud[] b;

    static {
        pud pudVar = new pud("DEFAULT", 0);
        a = pudVar;
        b = new pud[]{pudVar, new pud("SIGNED", 1), new pud("FIXED", 2)};
    }

    public static pud[] values() {
        return (pud[]) b.clone();
    }
}

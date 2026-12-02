// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class oid {
    public static final oid a;
    public static final /* synthetic */ oid[] b;

    static {
        oid oidVar = new oid("DEFAULT", 0);
        a = oidVar;
        b = new oid[]{oidVar, new oid("SIGNED", 1), new oid("FIXED", 2)};
    }

    public static oid[] values() {
        return (oid[]) b.clone();
    }
}

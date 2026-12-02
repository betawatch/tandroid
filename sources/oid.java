// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

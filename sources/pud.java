// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

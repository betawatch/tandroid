// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class khd {
    public static final khd a;
    public static final /* synthetic */ khd[] b;

    static {
        khd khdVar = new khd("DEFAULT", 0);
        a = khdVar;
        b = new khd[]{khdVar, new khd("SIGNED", 1), new khd("FIXED", 2)};
    }

    public static khd[] values() {
        return (khd[]) b.clone();
    }
}

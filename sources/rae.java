// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rae {
    public static final rae a;
    public static final /* synthetic */ rae[] b;

    static {
        rae raeVar = new rae("DEFAULT", 0);
        a = raeVar;
        b = new rae[]{raeVar, new rae("SIGNED", 1), new rae("FIXED", 2)};
    }

    public static rae[] values() {
        return (rae[]) b.clone();
    }
}

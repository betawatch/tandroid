// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class egd {
    public static final egd a;
    public static final /* synthetic */ egd[] b;

    static {
        egd egdVar = new egd("DEFAULT", 0);
        a = egdVar;
        b = new egd[]{egdVar, new egd("SIGNED", 1), new egd("FIXED", 2)};
    }

    public static egd[] values() {
        return (egd[]) b.clone();
    }
}

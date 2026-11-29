// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class afd {
    public static final afd a;
    public static final /* synthetic */ afd[] b;

    static {
        afd afdVar = new afd("DEFAULT", 0);
        a = afdVar;
        b = new afd[]{afdVar, new afd("SIGNED", 1), new afd("FIXED", 2)};
    }

    public static afd[] values() {
        return (afd[]) b.clone();
    }
}

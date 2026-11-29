// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class esd {
    public static final esd a;
    public static final /* synthetic */ esd[] b;

    static {
        esd esdVar = new esd("DEFAULT", 0);
        a = esdVar;
        b = new esd[]{esdVar, new esd("SIGNED", 1), new esd("FIXED", 2)};
    }

    public static esd[] values() {
        return (esd[]) b.clone();
    }
}

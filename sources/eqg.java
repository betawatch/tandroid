// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class eqg {
    public static final eqg a;
    public static final /* synthetic */ eqg[] b;

    static {
        eqg eqgVar = new eqg("DEFAULT", 0);
        a = eqgVar;
        b = new eqg[]{eqgVar, new eqg("SIGNED", 1), new eqg("FIXED", 2)};
    }

    public static eqg[] values() {
        return (eqg[]) b.clone();
    }
}

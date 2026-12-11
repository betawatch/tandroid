// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tld {
    public static final tld a;
    public static final /* synthetic */ tld[] b;

    static {
        tld tldVar = new tld("DEFAULT", 0);
        a = tldVar;
        b = new tld[]{tldVar, new tld("SIGNED", 1), new tld("FIXED", 2)};
    }

    public static tld[] values() {
        return (tld[]) b.clone();
    }
}

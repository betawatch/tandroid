// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class okd {
    public static final okd a;
    public static final /* synthetic */ okd[] b;

    static {
        okd okdVar = new okd("DEFAULT", 0);
        a = okdVar;
        b = new okd[]{okdVar, new okd("SIGNED", 1), new okd("FIXED", 2)};
    }

    public static okd[] values() {
        return (okd[]) b.clone();
    }
}

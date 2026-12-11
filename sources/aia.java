// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class aia {
    public static final aia a;
    public static final aia b;
    public static final /* synthetic */ aia[] c;

    static {
        aia aiaVar = new aia("CRASHLYTICS", 0);
        a = aiaVar;
        aia aiaVar2 = new aia("PERFORMANCE", 1);
        b = aiaVar2;
        c = new aia[]{aiaVar, aiaVar2, new aia("MATT_SAYS_HI", 2)};
    }

    public static aia valueOf(String str) {
        return (aia) Enum.valueOf(aia.class, str);
    }

    public static aia[] values() {
        return (aia[]) c.clone();
    }
}

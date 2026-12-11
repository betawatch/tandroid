// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ik {
    public static final ik a;
    public static final ik b;
    public static final /* synthetic */ ik[] c;

    static {
        ik ikVar = new ik("STARS", 0);
        a = ikVar;
        ik ikVar2 = new ik("TON", 1);
        b = ikVar2;
        c = new ik[]{ikVar, ikVar2};
    }

    public static ik valueOf(String str) {
        return (ik) Enum.valueOf(ik.class, str);
    }

    public static ik[] values() {
        return (ik[]) c.clone();
    }
}

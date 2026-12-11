// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tra {
    public static final tra a;
    public static final tra b;
    public static final /* synthetic */ tra[] c;

    static {
        tra traVar = new tra("GENERAL", 0);
        a = traVar;
        tra traVar2 = new tra("FALLBACK", 1);
        b = traVar2;
        c = new tra[]{traVar, traVar2};
    }

    public static tra valueOf(String str) {
        return (tra) Enum.valueOf(tra.class, str);
    }

    public static tra[] values() {
        return (tra[]) c.clone();
    }
}

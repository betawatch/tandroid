// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class el2 {
    public static final el2 a;
    public static final /* synthetic */ el2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    el2 EF0;

    static {
        el2 el2Var = new el2("UNKNOWN", 0);
        el2 el2Var2 = new el2("ANDROID_FIREBASE", 1);
        a = el2Var2;
        b = new el2[]{el2Var, el2Var2};
    }

    public static el2 valueOf(String str) {
        return (el2) Enum.valueOf(el2.class, str);
    }

    public static el2[] values() {
        return (el2[]) b.clone();
    }
}

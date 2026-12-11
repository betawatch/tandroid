// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rta {
    public static final rta a;
    public static final rta b;
    public static final /* synthetic */ rta[] c;

    static {
        rta rtaVar = new rta("ICON", 0);
        a = rtaVar;
        rta rtaVar2 = new rta("TEXT", 1);
        b = rtaVar2;
        c = new rta[]{rtaVar, rtaVar2};
    }

    public static rta valueOf(String str) {
        return (rta) Enum.valueOf(rta.class, str);
    }

    public static rta[] values() {
        return (rta[]) c.clone();
    }
}

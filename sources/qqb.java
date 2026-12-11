// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qqb {
    public static final qqb a;
    public static final qqb b;
    public static final qqb c;
    public static final /* synthetic */ qqb[] d;

    static {
        qqb qqbVar = new qqb("LEFT", 0);
        a = qqbVar;
        qqb qqbVar2 = new qqb("CENTER", 1);
        b = qqbVar2;
        qqb qqbVar3 = new qqb("RIGHT", 2);
        c = qqbVar3;
        d = new qqb[]{qqbVar, qqbVar2, qqbVar3};
    }

    public static qqb valueOf(String str) {
        return (qqb) Enum.valueOf(qqb.class, str);
    }

    public static qqb[] values() {
        return (qqb[]) d.clone();
    }
}

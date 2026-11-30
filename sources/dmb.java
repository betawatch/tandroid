// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dmb {
    public static final dmb a;
    public static final dmb b;
    public static final dmb c;
    public static final /* synthetic */ dmb[] d;

    static {
        dmb dmbVar = new dmb("LEFT", 0);
        a = dmbVar;
        dmb dmbVar2 = new dmb("CENTER", 1);
        b = dmbVar2;
        dmb dmbVar3 = new dmb("RIGHT", 2);
        c = dmbVar3;
        d = new dmb[]{dmbVar, dmbVar2, dmbVar3};
    }

    public static dmb valueOf(String str) {
        return (dmb) Enum.valueOf(dmb.class, str);
    }

    public static dmb[] values() {
        return (dmb[]) d.clone();
    }
}

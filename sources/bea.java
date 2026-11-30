// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bea {
    public static final bea a;
    public static final bea b;
    public static final /* synthetic */ bea[] c;

    static {
        bea beaVar = new bea("CRASHLYTICS", 0);
        a = beaVar;
        bea beaVar2 = new bea("PERFORMANCE", 1);
        b = beaVar2;
        c = new bea[]{beaVar, beaVar2, new bea("MATT_SAYS_HI", 2)};
    }

    public static bea valueOf(String str) {
        return (bea) Enum.valueOf(bea.class, str);
    }

    public static bea[] values() {
        return (bea[]) c.clone();
    }
}

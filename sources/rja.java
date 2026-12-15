// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rja {
    public static final rja a;
    public static final rja b;
    public static final /* synthetic */ rja[] c;

    static {
        rja rjaVar = new rja("CRASHLYTICS", 0);
        a = rjaVar;
        rja rjaVar2 = new rja("PERFORMANCE", 1);
        b = rjaVar2;
        c = new rja[]{rjaVar, rjaVar2, new rja("MATT_SAYS_HI", 2)};
    }

    public static rja valueOf(String str) {
        return (rja) Enum.valueOf(rja.class, str);
    }

    public static rja[] values() {
        return (rja[]) c.clone();
    }
}

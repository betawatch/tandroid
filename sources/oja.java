// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oja {
    public static final oja a;
    public static final oja b;
    public static final /* synthetic */ oja[] c;

    static {
        oja ojaVar = new oja("CRASHLYTICS", 0);
        a = ojaVar;
        oja ojaVar2 = new oja("PERFORMANCE", 1);
        b = ojaVar2;
        c = new oja[]{ojaVar, ojaVar2, new oja("MATT_SAYS_HI", 2)};
    }

    public static oja valueOf(String str) {
        return (oja) Enum.valueOf(oja.class, str);
    }

    public static oja[] values() {
        return (oja[]) c.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fxa {
    public static final fxa a;
    public static final fxa b;
    public static final /* synthetic */ fxa[] c;

    static {
        fxa fxaVar = new fxa("GLASS", 0);
        a = fxaVar;
        fxa fxaVar2 = new fxa("ACCENT", 1);
        b = fxaVar2;
        c = new fxa[]{fxaVar, fxaVar2};
    }

    public static fxa valueOf(String str) {
        return (fxa) Enum.valueOf(fxa.class, str);
    }

    public static fxa[] values() {
        return (fxa[]) c.clone();
    }
}

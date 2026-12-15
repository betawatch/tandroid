// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ita {
    public static final ita a;
    public static final ita b;
    public static final /* synthetic */ ita[] c;

    static {
        ita itaVar = new ita("GENERAL", 0);
        a = itaVar;
        ita itaVar2 = new ita("FALLBACK", 1);
        b = itaVar2;
        c = new ita[]{itaVar, itaVar2};
    }

    public static ita valueOf(String str) {
        return (ita) Enum.valueOf(ita.class, str);
    }

    public static ita[] values() {
        return (ita[]) c.clone();
    }
}

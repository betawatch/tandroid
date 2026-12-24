// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class exa {
    public static final exa a;
    public static final exa b;
    public static final /* synthetic */ exa[] c;

    static {
        exa exaVar = new exa("ICON", 0);
        a = exaVar;
        exa exaVar2 = new exa("TEXT", 1);
        b = exaVar2;
        c = new exa[]{exaVar, exaVar2};
    }

    public static exa valueOf(String str) {
        return (exa) Enum.valueOf(exa.class, str);
    }

    public static exa[] values() {
        return (exa[]) c.clone();
    }
}

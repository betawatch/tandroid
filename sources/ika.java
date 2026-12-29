// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ika {
    public static final ika a;
    public static final ika b;
    public static final /* synthetic */ ika[] c;

    static {
        ika ikaVar = new ika("CRASHLYTICS", 0);
        a = ikaVar;
        ika ikaVar2 = new ika("PERFORMANCE", 1);
        b = ikaVar2;
        c = new ika[]{ikaVar, ikaVar2, new ika("MATT_SAYS_HI", 2)};
    }

    public static ika valueOf(String str) {
        return (ika) Enum.valueOf(ika.class, str);
    }

    public static ika[] values() {
        return (ika[]) c.clone();
    }
}

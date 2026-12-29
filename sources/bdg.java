// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bdg {
    public static final bdg a;
    public static final /* synthetic */ bdg[] b;

    static {
        bdg bdgVar = new bdg("DEFAULT", 0);
        a = bdgVar;
        b = new bdg[]{bdgVar, new bdg("SIGNED", 1), new bdg("FIXED", 2)};
    }

    public static bdg[] values() {
        return (bdg[]) b.clone();
    }
}

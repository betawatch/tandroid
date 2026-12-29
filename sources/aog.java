// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aog {
    public static final aog a;
    public static final /* synthetic */ aog[] b;

    static {
        aog aogVar = new aog("DEFAULT", 0);
        a = aogVar;
        b = new aog[]{aogVar, new aog("SIGNED", 1), new aog("FIXED", 2)};
    }

    public static aog[] values() {
        return (aog[]) b.clone();
    }
}

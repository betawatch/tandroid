// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class feg {
    public static final feg a;
    public static final /* synthetic */ feg[] b;

    static {
        feg fegVar = new feg("DEFAULT", 0);
        a = fegVar;
        b = new feg[]{fegVar, new feg("SIGNED", 1), new feg("FIXED", 2)};
    }

    public static feg[] values() {
        return (feg[]) b.clone();
    }
}

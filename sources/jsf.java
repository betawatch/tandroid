// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jsf {
    public static final jsf a;
    public static final /* synthetic */ jsf[] b;

    static {
        jsf jsfVar = new jsf("DEFAULT", 0);
        a = jsfVar;
        b = new jsf[]{jsfVar, new jsf("SIGNED", 1), new jsf("FIXED", 2)};
    }

    public static jsf[] values() {
        return (jsf[]) b.clone();
    }
}

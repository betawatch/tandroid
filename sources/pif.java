// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pif {
    public static final pif a;
    public static final /* synthetic */ pif[] b;

    static {
        pif pifVar = new pif("DEFAULT", 0);
        a = pifVar;
        b = new pif[]{pifVar, new pif("SIGNED", 1), new pif("FIXED", 2)};
    }

    public static pif[] values() {
        return (pif[]) b.clone();
    }
}

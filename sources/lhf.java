// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lhf {
    public static final lhf a;
    public static final /* synthetic */ lhf[] b;

    static {
        lhf lhfVar = new lhf("DEFAULT", 0);
        a = lhfVar;
        b = new lhf[]{lhfVar, new lhf("SIGNED", 1), new lhf("FIXED", 2)};
    }

    public static lhf[] values() {
        return (lhf[]) b.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nbe {
    public static final nbe a;
    public static final /* synthetic */ nbe[] b;

    static {
        nbe nbeVar = new nbe("DEFAULT", 0);
        a = nbeVar;
        b = new nbe[]{nbeVar, new nbe("SIGNED", 1), new nbe("FIXED", 2)};
    }

    public static nbe[] values() {
        return (nbe[]) b.clone();
    }
}

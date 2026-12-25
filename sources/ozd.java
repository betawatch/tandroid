// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ozd {
    public static final ozd a;
    public static final /* synthetic */ ozd[] b;

    static {
        ozd ozdVar = new ozd("DEFAULT", 0);
        a = ozdVar;
        b = new ozd[]{ozdVar, new ozd("SIGNED", 1), new ozd("FIXED", 2)};
    }

    public static ozd[] values() {
        return (ozd[]) b.clone();
    }
}

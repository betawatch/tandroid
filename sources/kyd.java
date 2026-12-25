// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kyd {
    public static final kyd a;
    public static final /* synthetic */ kyd[] b;

    static {
        kyd kydVar = new kyd("DEFAULT", 0);
        a = kydVar;
        b = new kyd[]{kydVar, new kyd("SIGNED", 1), new kyd("FIXED", 2)};
    }

    public static kyd[] values() {
        return (kyd[]) b.clone();
    }
}

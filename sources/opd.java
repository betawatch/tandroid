// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class opd {
    public static final opd a;
    public static final /* synthetic */ opd[] b;

    static {
        opd opdVar = new opd("DEFAULT", 0);
        a = opdVar;
        b = new opd[]{opdVar, new opd("SIGNED", 1), new opd("FIXED", 2)};
    }

    public static opd[] values() {
        return (opd[]) b.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ovd {
    public static final ovd a;
    public static final /* synthetic */ ovd[] b;

    static {
        ovd ovdVar = new ovd("DEFAULT", 0);
        a = ovdVar;
        b = new ovd[]{ovdVar, new ovd("SIGNED", 1), new ovd("FIXED", 2)};
    }

    public static ovd[] values() {
        return (ovd[]) b.clone();
    }
}

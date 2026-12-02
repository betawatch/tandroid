// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class njd {
    public static final njd a;
    public static final /* synthetic */ njd[] b;

    static {
        njd njdVar = new njd("DEFAULT", 0);
        a = njdVar;
        b = new njd[]{njdVar, new njd("SIGNED", 1), new njd("FIXED", 2)};
    }

    public static njd[] values() {
        return (njd[]) b.clone();
    }
}

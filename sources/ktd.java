// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ktd {
    public static final ktd a;
    public static final /* synthetic */ ktd[] b;

    static {
        ktd ktdVar = new ktd("DEFAULT", 0);
        a = ktdVar;
        b = new ktd[]{ktdVar, new ktd("SIGNED", 1), new ktd("FIXED", 2)};
    }

    public static ktd[] values() {
        return (ktd[]) b.clone();
    }
}

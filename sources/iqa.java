// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class iqa {
    public static final iqa a;
    public static final iqa b;
    public static final /* synthetic */ iqa[] c;

    static {
        iqa iqaVar = new iqa("DEFAULT", 0);
        a = iqaVar;
        iqa iqaVar2 = new iqa("RECORDING", 1);
        b = iqaVar2;
        c = new iqa[]{iqaVar, iqaVar2};
    }

    public static iqa valueOf(String str) {
        return (iqa) Enum.valueOf(iqa.class, str);
    }

    public static iqa[] values() {
        return (iqa[]) c.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fua {
    public static final fua a;
    public static final fua b;
    public static final /* synthetic */ fua[] c;

    static {
        fua fuaVar = new fua("DEFAULT", 0);
        a = fuaVar;
        fua fuaVar2 = new fua("RECORDING", 1);
        b = fuaVar2;
        c = new fua[]{fuaVar, fuaVar2};
    }

    public static fua valueOf(String str) {
        return (fua) Enum.valueOf(fua.class, str);
    }

    public static fua[] values() {
        return (fua[]) c.clone();
    }
}

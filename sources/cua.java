// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cua {
    public static final cua a;
    public static final cua b;
    public static final /* synthetic */ cua[] c;

    static {
        cua cuaVar = new cua("DEFAULT", 0);
        a = cuaVar;
        cua cuaVar2 = new cua("RECORDING", 1);
        b = cuaVar2;
        c = new cua[]{cuaVar, cuaVar2};
    }

    public static cua valueOf(String str) {
        return (cua) Enum.valueOf(cua.class, str);
    }

    public static cua[] values() {
        return (cua[]) c.clone();
    }
}

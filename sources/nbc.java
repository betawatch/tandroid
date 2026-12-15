// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nbc {
    public static final nbc a;
    public static final nbc b;
    public static final nbc c;
    public static final /* synthetic */ nbc[] d;

    static {
        nbc nbcVar = new nbc("TOP", 0);
        a = nbcVar;
        nbc nbcVar2 = new nbc("LEFT", 1);
        b = nbcVar2;
        nbc nbcVar3 = new nbc("BOTTOM", 2);
        c = nbcVar3;
        d = new nbc[]{nbcVar, nbcVar2, nbcVar3};
    }

    public static nbc valueOf(String str) {
        return (nbc) Enum.valueOf(nbc.class, str);
    }

    public static nbc[] values() {
        return (nbc[]) d.clone();
    }
}

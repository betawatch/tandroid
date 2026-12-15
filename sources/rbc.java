// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rbc {
    public static final rbc a;
    public static final rbc b;
    public static final rbc c;
    public static final /* synthetic */ rbc[] d;

    static {
        rbc rbcVar = new rbc("TOP", 0);
        a = rbcVar;
        rbc rbcVar2 = new rbc("LEFT", 1);
        b = rbcVar2;
        rbc rbcVar3 = new rbc("BOTTOM", 2);
        c = rbcVar3;
        d = new rbc[]{rbcVar, rbcVar2, rbcVar3};
    }

    public static rbc valueOf(String str) {
        return (rbc) Enum.valueOf(rbc.class, str);
    }

    public static rbc[] values() {
        return (rbc[]) d.clone();
    }
}

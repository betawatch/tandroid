// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cob {
    public static final cob a;
    public static final cob b;
    public static final cob c;
    public static final /* synthetic */ cob[] d;

    static {
        cob cobVar = new cob("LEFT", 0);
        a = cobVar;
        cob cobVar2 = new cob("CENTER", 1);
        b = cobVar2;
        cob cobVar3 = new cob("RIGHT", 2);
        c = cobVar3;
        d = new cob[]{cobVar, cobVar2, cobVar3};
    }

    public static cob valueOf(String str) {
        return (cob) Enum.valueOf(cob.class, str);
    }

    public static cob[] values() {
        return (cob[]) d.clone();
    }
}

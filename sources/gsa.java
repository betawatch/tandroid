// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gsa {
    public static final gsa a;
    public static final gsa b;
    public static final /* synthetic */ gsa[] c;

    static {
        gsa gsaVar = new gsa("DEFAULT", 0);
        a = gsaVar;
        gsa gsaVar2 = new gsa("RECORDING", 1);
        b = gsaVar2;
        c = new gsa[]{gsaVar, gsaVar2};
    }

    public static gsa valueOf(String str) {
        return (gsa) Enum.valueOf(gsa.class, str);
    }

    public static gsa[] values() {
        return (gsa[]) c.clone();
    }
}

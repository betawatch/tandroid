// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nta {
    public static final nta a;
    public static final nta b;
    public static final /* synthetic */ nta[] c;

    static {
        nta ntaVar = new nta("ICON", 0);
        a = ntaVar;
        nta ntaVar2 = new nta("TEXT", 1);
        b = ntaVar2;
        c = new nta[]{ntaVar, ntaVar2};
    }

    public static nta valueOf(String str) {
        return (nta) Enum.valueOf(nta.class, str);
    }

    public static nta[] values() {
        return (nta[]) c.clone();
    }
}

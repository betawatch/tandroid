// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class goa {
    public static final goa a;
    public static final goa b;
    public static final /* synthetic */ goa[] c;

    static {
        goa goaVar = new goa("GLASS", 0);
        a = goaVar;
        goa goaVar2 = new goa("ACCENT", 1);
        b = goaVar2;
        c = new goa[]{goaVar, goaVar2};
    }

    public static goa valueOf(String str) {
        return (goa) Enum.valueOf(goa.class, str);
    }

    public static goa[] values() {
        return (goa[]) c.clone();
    }
}

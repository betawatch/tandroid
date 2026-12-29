// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iva {
    public static final iva a;
    public static final iva b;
    public static final /* synthetic */ iva[] c;

    static {
        iva ivaVar = new iva("GLASS", 0);
        a = ivaVar;
        iva ivaVar2 = new iva("ACCENT", 1);
        b = ivaVar2;
        c = new iva[]{ivaVar, ivaVar2};
    }

    public static iva valueOf(String str) {
        return (iva) Enum.valueOf(iva.class, str);
    }

    public static iva[] values() {
        return (iva[]) c.clone();
    }
}

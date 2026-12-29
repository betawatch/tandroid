// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hva {
    public static final hva a;
    public static final hva b;
    public static final /* synthetic */ hva[] c;

    static {
        hva hvaVar = new hva("ICON", 0);
        a = hvaVar;
        hva hvaVar2 = new hva("TEXT", 1);
        b = hvaVar2;
        c = new hva[]{hvaVar, hvaVar2};
    }

    public static hva valueOf(String str) {
        return (hva) Enum.valueOf(hva.class, str);
    }

    public static hva[] values() {
        return (hva[]) c.clone();
    }
}

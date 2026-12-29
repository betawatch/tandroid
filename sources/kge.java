// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kge {
    public static final kge a;
    public static final kge b;
    public static final kge c;
    public static final /* synthetic */ kge[] d;

    static {
        kge kgeVar = new kge("LEFT", 0);
        a = kgeVar;
        kge kgeVar2 = new kge("CENTER", 1);
        b = kgeVar2;
        kge kgeVar3 = new kge("RIGHT", 2);
        c = kgeVar3;
        d = new kge[]{kgeVar, kgeVar2, kgeVar3};
    }

    public static kge valueOf(String str) {
        return (kge) Enum.valueOf(kge.class, str);
    }

    public static kge[] values() {
        return (kge[]) d.clone();
    }
}

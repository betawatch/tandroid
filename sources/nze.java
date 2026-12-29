// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nze {
    public static final nze a;
    public static final nze b;
    public static final nze c;
    public static final /* synthetic */ nze[] d;

    static {
        nze nzeVar = new nze("TOP", 0);
        a = nzeVar;
        nze nzeVar2 = new nze("LEFT", 1);
        b = nzeVar2;
        nze nzeVar3 = new nze("BOTTOM", 2);
        c = nzeVar3;
        d = new nze[]{nzeVar, nzeVar2, nzeVar3};
    }

    public static nze valueOf(String str) {
        return (nze) Enum.valueOf(nze.class, str);
    }

    public static nze[] values() {
        return (nze[]) d.clone();
    }
}

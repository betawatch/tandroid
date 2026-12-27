// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nkd {
    public static final nkd a;
    public static final nkd b;
    public static final nkd c;
    public static final /* synthetic */ nkd[] d;

    static {
        nkd nkdVar = new nkd("LEFT", 0);
        a = nkdVar;
        nkd nkdVar2 = new nkd("CENTER", 1);
        b = nkdVar2;
        nkd nkdVar3 = new nkd("RIGHT", 2);
        c = nkdVar3;
        d = new nkd[]{nkdVar, nkdVar2, nkdVar3};
    }

    public static nkd valueOf(String str) {
        return (nkd) Enum.valueOf(nkd.class, str);
    }

    public static nkd[] values() {
        return (nkd[]) d.clone();
    }
}

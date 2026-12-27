// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v3e {
    public static final v3e a;
    public static final v3e b;
    public static final v3e c;
    public static final /* synthetic */ v3e[] d;

    static {
        v3e v3eVar = new v3e("TOP", 0);
        a = v3eVar;
        v3e v3eVar2 = new v3e("LEFT", 1);
        b = v3eVar2;
        v3e v3eVar3 = new v3e("BOTTOM", 2);
        c = v3eVar3;
        d = new v3e[]{v3eVar, v3eVar2, v3eVar3};
    }

    public static v3e valueOf(String str) {
        return (v3e) Enum.valueOf(v3e.class, str);
    }

    public static v3e[] values() {
        return (v3e[]) d.clone();
    }
}

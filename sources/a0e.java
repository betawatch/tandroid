// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a0e {
    public static final a0e a;
    public static final /* synthetic */ a0e[] b;

    static {
        a0e a0eVar = new a0e("DEFAULT", 0);
        a = a0eVar;
        b = new a0e[]{a0eVar, new a0e("SIGNED", 1), new a0e("FIXED", 2)};
    }

    public static a0e[] values() {
        return (a0e[]) b.clone();
    }
}

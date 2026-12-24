// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tzd {
    public static final tzd a;
    public static final /* synthetic */ tzd[] b;

    static {
        tzd tzdVar = new tzd("DEFAULT", 0);
        a = tzdVar;
        b = new tzd[]{tzdVar, new tzd("SIGNED", 1), new tzd("FIXED", 2)};
    }

    public static tzd[] values() {
        return (tzd[]) b.clone();
    }
}

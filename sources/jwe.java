// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jwe {
    public static final jwe a;
    public static final jwe b;
    public static final jwe c;
    public static final /* synthetic */ jwe[] d;

    static {
        jwe jweVar = new jwe("TOP", 0);
        a = jweVar;
        jwe jweVar2 = new jwe("LEFT", 1);
        b = jweVar2;
        jwe jweVar3 = new jwe("BOTTOM", 2);
        c = jweVar3;
        d = new jwe[]{jweVar, jweVar2, jweVar3};
    }

    public static jwe valueOf(String str) {
        return (jwe) Enum.valueOf(jwe.class, str);
    }

    public static jwe[] values() {
        return (jwe[]) d.clone();
    }
}

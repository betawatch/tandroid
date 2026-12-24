// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gec {
    public static final gec a;
    public static final gec b;
    public static final gec c;
    public static final /* synthetic */ gec[] d;

    static {
        gec gecVar = new gec("TOP", 0);
        a = gecVar;
        gec gecVar2 = new gec("LEFT", 1);
        b = gecVar2;
        gec gecVar3 = new gec("BOTTOM", 2);
        c = gecVar3;
        d = new gec[]{gecVar, gecVar2, gecVar3};
    }

    public static gec valueOf(String str) {
        return (gec) Enum.valueOf(gec.class, str);
    }

    public static gec[] values() {
        return (gec[]) d.clone();
    }
}

// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r2c {
    public static final r2c a;
    public static final r2c b;
    public static final r2c c;
    public static final /* synthetic */ r2c[] d;

    static {
        r2c r2cVar = new r2c("LEFT", 0);
        a = r2cVar;
        r2c r2cVar2 = new r2c("CENTER", 1);
        b = r2cVar2;
        r2c r2cVar3 = new r2c("RIGHT", 2);
        c = r2cVar3;
        d = new r2c[]{r2cVar, r2cVar2, r2cVar3};
    }

    public static r2c valueOf(String str) {
        return (r2c) Enum.valueOf(r2c.class, str);
    }

    public static r2c[] values() {
        return (r2c[]) d.clone();
    }
}

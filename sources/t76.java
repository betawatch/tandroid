// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class t76 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public t76(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static t76 a(int i, int i2) {
        return new t76(i, i2, -1, null, null);
    }

    public static t76 b(int i, int i2, String str) {
        return new t76(i, -1, i2, null, str);
    }
}

// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class kb6 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public kb6(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static kb6 a(int i, int i2) {
        return new kb6(i, i2, -1, null, null);
    }

    public static kb6 b(int i, int i2, String str) {
        return new kb6(i, -1, i2, null, str);
    }
}

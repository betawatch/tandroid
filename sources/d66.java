// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class d66 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public d66(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static d66 a(int i, int i2) {
        return new d66(i, i2, -1, null, null);
    }

    public static d66 b(int i, int i2, String str) {
        return new d66(i, -1, i2, null, str);
    }
}

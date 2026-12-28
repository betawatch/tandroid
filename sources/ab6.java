// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ab6 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public ab6(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static ab6 a(int i, int i2) {
        return new ab6(i, i2, -1, null, null);
    }

    public static ab6 b(int i, int i2, String str) {
        return new ab6(i, -1, i2, null, str);
    }
}

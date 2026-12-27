// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class eh6 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public eh6(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static eh6 a(int i, int i2) {
        return new eh6(i, i2, -1, null, null);
    }

    public static eh6 b(int i, int i2, String str) {
        return new eh6(i, -1, i2, null, str);
    }
}

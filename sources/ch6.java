// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ch6 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public ch6(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static ch6 a(int i, int i2) {
        return new ch6(i, i2, -1, null, null);
    }

    public static ch6 b(int i, int i2, String str) {
        return new ch6(i, -1, i2, null, str);
    }
}

// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class eb6 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public eb6(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    public static eb6 a(int i, int i2) {
        return new eb6(i, i2, -1, null, null);
    }

    public static eb6 b(int i, int i2, String str) {
        return new eb6(i, -1, i2, null, str);
    }
}

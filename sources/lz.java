// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lz {
    public static final lz j = new lz(0, 0, 0, 0, 0, 0, 0, 0, false);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public lz(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SheetInsets{");
        sb.append(this.b);
        sb.append(",");
        sb.append(this.c);
        sb.append(",");
        sb.append(this.d);
        sb.append(",");
        sb.append(this.e);
        sb.append(" nav=");
        sb.append(this.f);
        sb.append(" ime=");
        sb.append(this.g);
        sb.append(" corners=");
        sb.append(this.h);
        sb.append(",");
        sb.append(this.i);
        return y40.k(sb, this.a ? "" : " none", "}");
    }
}

// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class iy {
    public static final iy j = new iy(0, 0, 0, 0, 0, 0, 0, 0, false);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public iy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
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
        return m00.k(sb, this.a ? "" : " none", "}");
    }
}

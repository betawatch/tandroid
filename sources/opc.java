// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class opc extends o3 {
    public static final /* synthetic */ yl4 h;
    public static final /* synthetic */ yl4 n;
    public static final /* synthetic */ yl4 r;
    public int e;
    public int[] f;

    static {
        sb4 sb4Var = new sb4(opc.class, "VideoMediaHeaderBox.java");
        h = sb4Var.e(sb4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = sb4Var.e(sb4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        sb4Var.e(sb4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        sb4Var.e(sb4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = i1f.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = i1f.f(byteBuffer);
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        j1f.d(this.e, byteBuffer);
        for (int i : this.f) {
            j1f.d(i, byteBuffer);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        aia b = sb4.b(r, this, this);
        cl9.a().getClass();
        cl9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        ds1.s(sb4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        yl4 yl4Var = n;
        ds1.s(sb4.b(yl4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        ds1.s(sb4.b(yl4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        ds1.s(sb4.b(yl4Var, this, this));
        return qs9.k(sb, this.f[2], "]");
    }
}

// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class flc extends o3 {
    public static final /* synthetic */ gj4 h;
    public static final /* synthetic */ gj4 n;
    public static final /* synthetic */ gj4 r;
    public int e;
    public int[] f;

    static {
        va4 va4Var = new va4(flc.class, "VideoMediaHeaderBox.java");
        h = va4Var.e(va4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = va4Var.e(va4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        va4Var.e(va4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        va4Var.e(va4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = uwe.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = uwe.f(byteBuffer);
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        wwe.d(this.e, byteBuffer);
        for (int i : this.f) {
            wwe.d(i, byteBuffer);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        d5d b = va4.b(r, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        dq1.r(va4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        gj4 gj4Var = n;
        dq1.r(va4.b(gj4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        dq1.r(va4.b(gj4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        dq1.r(va4.b(gj4Var, this, this));
        return ep9.k(sb, this.f[2], "]");
    }
}

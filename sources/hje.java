// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hje extends o3 {
    public static final /* synthetic */ yo4 h;
    public static final /* synthetic */ yo4 n;
    public static final /* synthetic */ yo4 r;
    public int e;
    public int[] f;

    static {
        bg4 bg4Var = new bg4(hje.class, "VideoMediaHeaderBox.java");
        h = bg4Var.e(bg4Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = bg4Var.e(bg4Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        bg4Var.e(bg4Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        bg4Var.e(bg4Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = owg.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = owg.f(byteBuffer);
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        swg.d(this.e, byteBuffer);
        for (int i : this.f) {
            swg.d(i, byteBuffer);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        e4f b = bg4.b(r, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        wr1.q(bg4.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        yo4 yo4Var = n;
        wr1.q(bg4.b(yo4Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        wr1.q(bg4.b(yo4Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        wr1.q(bg4.b(yo4Var, this, this));
        return uwb.j(sb, this.f[2], "]");
    }
}

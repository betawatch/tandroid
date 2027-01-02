// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fnf extends p3 {
    public static final /* synthetic */ ya3 h;
    public static final /* synthetic */ ya3 n;
    public static final /* synthetic */ ya3 r;
    public int e;
    public int[] f;

    static {
        u84 u84Var = new u84(fnf.class, "VideoMediaHeaderBox.java");
        h = u84Var.e(u84Var.d("getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "int"));
        n = u84Var.e(u84Var.d("getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "[I"));
        r = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "java.lang.String"));
        u84Var.e(u84Var.d("setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "void"));
        u84Var.e(u84Var.d("setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "int", "graphicsmode", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = l1i.f(byteBuffer);
        this.f = new int[3];
        for (int i = 0; i < 3; i++) {
            this.f[i] = l1i.f(byteBuffer);
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        o1i.d(this.e, byteBuffer);
        for (int i : this.f) {
            o1i.d(i, byteBuffer);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return 12L;
    }

    public final String toString() {
        m7g b = u84.b(r, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder("VideoMediaHeaderBox[graphicsmode=");
        op1.q(u84.b(h, this, this));
        sb.append(this.e);
        sb.append(";opcolor0=");
        ya3 ya3Var = n;
        op1.q(u84.b(ya3Var, this, this));
        sb.append(this.f[0]);
        sb.append(";opcolor1=");
        op1.q(u84.b(ya3Var, this, this));
        sb.append(this.f[1]);
        sb.append(";opcolor2=");
        op1.q(u84.b(ya3Var, this, this));
        return dja.k(sb, this.f[2], "]");
    }
}

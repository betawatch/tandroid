// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qma extends p3 {
    public static final /* synthetic */ ya3 f;
    public static final /* synthetic */ ya3 h;
    public float e;

    static {
        u84 u84Var = new u84(qma.class, "SoundMediaHeaderBox.java");
        f = u84Var.e(u84Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = l1i.e(byteBuffer);
        l1i.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        o1i.c(byteBuffer, this.e);
        o1i.d(0, byteBuffer);
    }

    public final String toString() {
        m7g b = u84.b(h, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        op1.q(u84.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mra extends p3 {
    public static final /* synthetic */ lh3 f;
    public static final /* synthetic */ lh3 h;
    public float e;

    static {
        ma4 ma4Var = new ma4(mra.class, "SoundMediaHeaderBox.java");
        f = ma4Var.e(ma4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = i1i.e(byteBuffer);
        i1i.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        l1i.c(byteBuffer, this.e);
        l1i.d(0, byteBuffer);
    }

    public final String toString() {
        sca b = ma4.b(h, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        vp1.q(ma4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

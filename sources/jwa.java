// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jwa extends o3 {
    public static final /* synthetic */ ae3 f;
    public static final /* synthetic */ ae3 h;
    public float e;

    static {
        mc4 mc4Var = new mc4(jwa.class, "SoundMediaHeaderBox.java");
        f = mc4Var.e(mc4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lph.e(byteBuffer);
        lph.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mph.c(byteBuffer, this.e);
        mph.d(0, byteBuffer);
    }

    public final String toString() {
        fha b = mc4.b(h, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        mq1.q(mc4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

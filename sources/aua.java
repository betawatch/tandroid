// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class aua extends o3 {
    public static final /* synthetic */ gj4 f;
    public static final /* synthetic */ gj4 h;
    public float e;

    static {
        va4 va4Var = new va4(aua.class, "SoundMediaHeaderBox.java");
        f = va4Var.e(va4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = va4Var.e(va4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = uwe.e(byteBuffer);
        uwe.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        wwe.c(byteBuffer, this.e);
        wwe.d(0, byteBuffer);
    }

    public final String toString() {
        d5d b = va4.b(h, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        dq1.r(va4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

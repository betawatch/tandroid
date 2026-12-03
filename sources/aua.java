// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        this.e = vwe.e(byteBuffer);
        vwe.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        xwe.c(byteBuffer, this.e);
        xwe.d(0, byteBuffer);
    }

    public final String toString() {
        d5d b = va4.b(h, this, this);
        kh9.a().getClass();
        kh9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        cq1.r(va4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

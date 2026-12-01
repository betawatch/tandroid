// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gta extends o3 {
    public static final /* synthetic */ mi4 f;
    public static final /* synthetic */ mi4 h;
    public float e;

    static {
        ba4 ba4Var = new ba4(gta.class, "SoundMediaHeaderBox.java");
        f = ba4Var.e(ba4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = wve.e(byteBuffer);
        wve.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        yve.c(byteBuffer, this.e);
        yve.d(0, byteBuffer);
    }

    public final String toString() {
        d4d b = ba4.b(h, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        pp1.r(ba4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

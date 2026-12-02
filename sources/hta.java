// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hta extends o3 {
    public static final /* synthetic */ li4 f;
    public static final /* synthetic */ li4 h;
    public float e;

    static {
        aa4 aa4Var = new aa4(hta.class, "SoundMediaHeaderBox.java");
        f = aa4Var.e(aa4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = xve.e(byteBuffer);
        xve.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        zve.c(byteBuffer, this.e);
        zve.d(0, byteBuffer);
    }

    public final String toString() {
        e4d b = aa4.b(h, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        pp1.r(aa4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

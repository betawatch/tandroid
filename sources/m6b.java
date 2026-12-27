// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m6b extends o3 {
    public static final /* synthetic */ yo4 f;
    public static final /* synthetic */ yo4 h;
    public float e;

    static {
        bg4 bg4Var = new bg4(m6b.class, "SoundMediaHeaderBox.java");
        f = bg4Var.e(bg4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = owg.e(byteBuffer);
        owg.f(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        swg.c(byteBuffer, this.e);
        swg.d(0, byteBuffer);
    }

    public final String toString() {
        e4f b = bg4.b(h, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        wr1.q(bg4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

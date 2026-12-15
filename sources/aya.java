// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class aya extends o3 {
    public static final /* synthetic */ yl4 f;
    public static final /* synthetic */ yl4 h;
    public float e;

    static {
        sb4 sb4Var = new sb4(aya.class, "SoundMediaHeaderBox.java");
        f = sb4Var.e(sb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = k1f.e(byteBuffer);
        k1f.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        l1f.c(byteBuffer, this.e);
        l1f.d(0, byteBuffer);
    }

    public final String toString() {
        cia b = sb4.b(h, this, this);
        el9.a().getClass();
        el9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        ds1.s(sb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

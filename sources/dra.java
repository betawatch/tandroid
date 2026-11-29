// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dra extends o3 {
    public static final /* synthetic */ tk3 f;
    public static final /* synthetic */ tk3 h;
    public float e;

    static {
        x94 x94Var = new x94(dra.class, "SoundMediaHeaderBox.java");
        f = x94Var.e(x94Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = jte.e(byteBuffer);
        jte.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        mte.c(byteBuffer, this.e);
        mte.d(0, byteBuffer);
    }

    public final String toString() {
        t1d b = x94.b(h, this, this);
        te9.a().getClass();
        te9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        bq1.r(x94.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

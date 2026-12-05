// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nva extends o3 {
    public static final /* synthetic */ qj4 f;
    public static final /* synthetic */ qj4 h;
    public float e;

    static {
        ua4 ua4Var = new ua4(nva.class, "SoundMediaHeaderBox.java");
        f = ua4Var.e(ua4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lye.e(byteBuffer);
        lye.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        nye.c(byteBuffer, this.e);
        nye.d(0, byteBuffer);
    }

    public final String toString() {
        s6d b = ua4.b(h, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        cq1.s(ua4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}

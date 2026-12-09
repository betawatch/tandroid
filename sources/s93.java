// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s93 implements hl0 {
    public static final znb d = b9f.a(new t50((byte) 1));
    public final cn7 a;
    public final i37 b;
    public final int c;

    public s93(qd qdVar) {
        this.b = new i37((Context) qdVar.c, (byte) 19);
        cn7 cn7Var = (cn7) d.get();
        cn7Var.getClass();
        this.a = cn7Var;
        this.c = qdVar.b;
    }

    @Override // hl0
    public final qd6 F(gz6 gz6Var) {
        byte[] bArr = gz6Var.k;
        if (bArr != null) {
            return Q(bArr);
        }
        Uri uri = gz6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new r93(this, uri, (byte) 1));
    }

    @Override // hl0
    public final qd6 Q(byte[] bArr) {
        return this.a.a(new r93(this, bArr, (byte) 0));
    }
}

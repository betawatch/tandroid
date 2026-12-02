// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class p83 implements ik0 {
    public static final pkb d = k5f.a(new v40((byte) 1));
    public final mk7 a;
    public final t07 b;
    public final int c;

    public p83(dd ddVar) {
        this.b = new t07((Context) ddVar.c, (byte) 20);
        mk7 mk7Var = (mk7) d.get();
        mk7Var.getClass();
        this.a = mk7Var;
        this.c = ddVar.b;
    }

    @Override // ik0
    public final bb6 G(qw6 qw6Var) {
        byte[] bArr = qw6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = qw6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new o83(this, uri, (byte) 1));
    }

    @Override // ik0
    public final bb6 O(byte[] bArr) {
        return this.a.a(new o83(this, bArr, (byte) 0));
    }
}

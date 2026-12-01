// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class p83 implements ik0 {
    public static final okb d = j5f.a(new v40((byte) 1));
    public final mk7 a;
    public final u07 b;
    public final int c;

    public p83(dd ddVar) {
        this.b = new u07((Context) ddVar.c, (byte) 20);
        mk7 mk7Var = (mk7) d.get();
        mk7Var.getClass();
        this.a = mk7Var;
        this.c = ddVar.b;
    }

    @Override // ik0
    public final bb6 G(rw6 rw6Var) {
        byte[] bArr = rw6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = rw6Var.n;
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

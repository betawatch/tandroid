// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r83 implements xk0 {
    public static final mib d = z2f.a(new l50((byte) 1));
    public final ej7 a;
    public final nz6 b;
    public final int c;

    public r83(ee eeVar) {
        this.b = new nz6((Context) eeVar.c, (byte) 20);
        ej7 ej7Var = (ej7) d.get();
        ej7Var.getClass();
        this.a = ej7Var;
        this.c = eeVar.b;
    }

    @Override // xk0
    public final v96 G(lv6 lv6Var) {
        byte[] bArr = lv6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = lv6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new q83(this, uri, (byte) 1));
    }

    @Override // xk0
    public final v96 O(byte[] bArr) {
        return this.a.a(new q83(this, bArr, (byte) 0));
    }
}

// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class i93 implements vk0 {
    public static final hlb d = i6f.a(new i50((byte) 1));
    public final el7 a;
    public final m17 b;
    public final int c;

    public i93(ld ldVar) {
        this.b = new m17((Context) ldVar.c, (byte) 20);
        el7 el7Var = (el7) d.get();
        el7Var.getClass();
        this.a = el7Var;
        this.c = ldVar.b;
    }

    @Override // vk0
    public final ub6 F(jx6 jx6Var) {
        byte[] bArr = jx6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = jx6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new h93(this, uri, (byte) 1));
    }

    @Override // vk0
    public final ub6 O(byte[] bArr) {
        return this.a.a(new h93(this, bArr, (byte) 0));
    }
}

// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s73 implements xj0 {
    public static final cib d = n2f.a(new l40((byte) 1));
    public final ii7 a;
    public final th2 b;
    public final int c;

    public s73(dd ddVar) {
        this.b = new th2((Context) ddVar.c);
        ii7 ii7Var = (ii7) d.get();
        ii7Var.getClass();
        this.a = ii7Var;
        this.c = ddVar.b;
    }

    @Override // xj0
    public final a96 X(ru6 ru6Var) {
        byte[] bArr = ru6Var.k;
        if (bArr != null) {
            return b0(bArr);
        }
        Uri uri = ru6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new r73(this, uri, (byte) 1));
    }

    @Override // xj0
    public final a96 b0(byte[] bArr) {
        return this.a.a(new r73(this, bArr, (byte) 0));
    }
}

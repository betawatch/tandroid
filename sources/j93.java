// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class j93 implements wk0 {
    public static final ilb d = i6f.a(new j50((byte) 1));
    public final fl7 a;
    public final o17 b;
    public final int c;

    public j93(md mdVar) {
        this.b = new o17((Context) mdVar.c, (byte) 20);
        fl7 fl7Var = (fl7) d.get();
        fl7Var.getClass();
        this.a = fl7Var;
        this.c = mdVar.b;
    }

    @Override // wk0
    public final wb6 F(lx6 lx6Var) {
        byte[] bArr = lx6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = lx6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new i93(this, uri, (byte) 1));
    }

    @Override // wk0
    public final wb6 O(byte[] bArr) {
        return this.a.a(new i93(this, bArr, (byte) 0));
    }
}

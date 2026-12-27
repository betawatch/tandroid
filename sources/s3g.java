// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s3g extends w63 {
    public final nt7 b;

    public s3g(nt7 nt7Var) {
        super((byte) 4);
        this.b = nt7Var;
    }

    @Override // w63
    public final Object a(Object obj) {
        oy5 oy5Var = (oy5) obj;
        Context b = this.b.b();
        wb5.b.getClass();
        return new pmg(oy5Var, qc5.a(b) >= 204700000 ? new vte(b, oy5Var) : new j61(b, oy5Var), qfh.c());
    }
}

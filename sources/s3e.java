// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s3e extends i33 {
    public final vj7 b;

    public s3e(vj7 vj7Var) {
        super((byte) 4);
        this.b = vj7Var;
    }

    @Override // i33
    public final Object a(Object obj) {
        lp5 lp5Var = (lp5) obj;
        Context b = this.b.b();
        z25.b.getClass();
        return new sme(lp5Var, s35.a(b) >= 204700000 ? new xtc(b, lp5Var) : new c41(b, lp5Var), tff.c());
    }
}

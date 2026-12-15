// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b9e extends x43 {
    public final zm7 b;

    public b9e(zm7 zm7Var) {
        super((byte) 4);
        this.b = zm7Var;
    }

    @Override // x43
    public final Object a(Object obj) {
        us5 us5Var = (us5) obj;
        Context b = this.b.b();
        e65.b.getClass();
        return new ase(us5Var, x65.a(b) >= 204700000 ? new dzc(b, us5Var) : new z41(b, us5Var), blf.c());
    }
}

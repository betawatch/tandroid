// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class t3e extends i33 {
    public final vj7 b;

    public t3e(vj7 vj7Var) {
        super((byte) 4);
        this.b = vj7Var;
    }

    @Override // i33
    public final Object a(Object obj) {
        kp5 kp5Var = (kp5) obj;
        Context b = this.b.b();
        y25.b.getClass();
        return new tme(kp5Var, r35.a(b) >= 204700000 ? new ztc(b, kp5Var) : new c41(b, kp5Var), uff.c());
    }
}

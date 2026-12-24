// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj3 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ nj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.Q1 = (Long) obj;
                om3Var.r5();
                break;
            default:
                om3Var.r4((TL_account.TL_birthday) obj);
                break;
        }
    }
}

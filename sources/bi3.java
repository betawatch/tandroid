// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ bi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.Q1 = (Long) obj;
                bl3Var.q5();
                break;
            default:
                bl3Var.q4((TL_account.TL_birthday) obj);
                break;
        }
    }
}

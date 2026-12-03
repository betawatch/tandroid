// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi3 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ qi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.Q1 = (Long) obj;
                rl3Var.q5();
                break;
            default:
                rl3Var.q4((TL_account.TL_birthday) obj);
                break;
        }
    }
}

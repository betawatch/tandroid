// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ an3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.T1 = (Long) obj;
                zp3Var.y5();
                break;
            default:
                zp3Var.y4((TL_account.TL_birthday) obj);
                break;
        }
    }
}

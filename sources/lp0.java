// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp0 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up0 b;

    public /* synthetic */ lp0(up0 up0Var, byte b) {
        this.a = b;
        this.b = up0Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        up0 up0Var = this.b;
        switch (b) {
            case 0:
                up0Var.V = (ii1) obj;
                break;
            default:
                bm.f3(new d40(up0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                break;
        }
    }
}

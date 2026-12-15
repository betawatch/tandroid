// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp0 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up0 b;

    public /* synthetic */ lp0(up0 up0Var, byte b) {
        this.a = b;
        this.b = up0Var;
    }

    @Override // qmc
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

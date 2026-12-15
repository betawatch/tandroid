// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp0 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up0 b;

    public /* synthetic */ lp0(up0 up0Var, byte b) {
        this.a = b;
        this.b = up0Var;
    }

    @Override // zmc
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

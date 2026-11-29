// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp0 b;

    public /* synthetic */ cp0(lp0 lp0Var, byte b) {
        this.a = b;
        this.b = lp0Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        lp0 lp0Var = this.b;
        switch (b) {
            case 0:
                lp0Var.V = (wh1) obj;
                break;
            default:
                hm.c3(new x30(lp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                break;
        }
    }
}

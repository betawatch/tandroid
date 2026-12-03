// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp0 b;

    public /* synthetic */ ap0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                jp0Var.V = (yh1) obj;
                break;
            default:
                pl.e3(new x30(jp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                break;
        }
    }
}

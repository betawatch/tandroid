// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;

    public /* synthetic */ jp0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.V = (fi1) obj;
                break;
            default:
                bm.g3(new d40(sp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                break;
        }
    }
}

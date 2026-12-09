// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp0 b;

    public /* synthetic */ kp0(tp0 tp0Var, byte b) {
        this.a = b;
        this.b = tp0Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        tp0 tp0Var = this.b;
        switch (b) {
            case 0:
                tp0Var.V = (hi1) obj;
                break;
            default:
                bm.f3(new f40(tp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                break;
        }
    }
}

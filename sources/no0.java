// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo0 b;

    public /* synthetic */ no0(wo0 wo0Var, byte b) {
        this.a = b;
        this.b = wo0Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        wo0 wo0Var = this.b;
        switch (b) {
            case 0:
                wo0Var.V = (kh1) obj;
                break;
            default:
                gl.d3(new j30(wo0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                break;
        }
    }
}

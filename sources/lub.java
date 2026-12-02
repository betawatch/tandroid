// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lub implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ lub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.p1 = ((Float) obj).floatValue();
                uvbVar.z0.invalidate();
                uvbVar.X0();
                break;
            case 1:
                uvbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                uvbVar.W1 = true;
                uvbVar.m1(true);
                uvbVar.V1 = false;
                break;
            default:
                uvbVar.Y0((kh1) obj);
                break;
        }
    }
}

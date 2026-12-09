// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uxb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzb b;

    public /* synthetic */ uxb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        dzb dzbVar = this.b;
        switch (b) {
            case 0:
                dzbVar.p1 = ((Float) obj).floatValue();
                dzbVar.z0.invalidate();
                dzbVar.X0();
                break;
            case 1:
                dzbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                dzbVar.W1 = true;
                dzbVar.m1(true);
                dzbVar.V1 = false;
                break;
            default:
                dzbVar.Y0((hi1) obj);
                break;
        }
    }
}

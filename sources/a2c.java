// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2c implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k3c b;

    public /* synthetic */ a2c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        k3c k3cVar = this.b;
        switch (b) {
            case 0:
                k3cVar.p1 = ((Float) obj).floatValue();
                k3cVar.z0.invalidate();
                k3cVar.Y0();
                break;
            case 1:
                k3cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                k3cVar.W1 = true;
                k3cVar.n1(true);
                k3cVar.V1 = false;
                break;
            default:
                k3cVar.Z0((fi1) obj);
                break;
        }
    }
}

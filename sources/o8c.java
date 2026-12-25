// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8c implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9c b;

    public /* synthetic */ o8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.s1 = ((Float) obj).floatValue();
                y9cVar.C0.invalidate();
                y9cVar.f1();
                break;
            case 1:
                y9cVar.a2 = (TL_stories.TL_premium_boostsStatus) obj;
                y9cVar.Z1 = true;
                y9cVar.u1(true);
                y9cVar.Y1 = false;
                break;
            default:
                y9cVar.g1((yj1) obj);
                break;
        }
    }
}

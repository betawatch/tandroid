// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class swb implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cyb b;

    public /* synthetic */ swb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        cyb cybVar = this.b;
        switch (b) {
            case 0:
                cybVar.p1 = ((Float) obj).floatValue();
                cybVar.z0.invalidate();
                cybVar.X0();
                break;
            case 1:
                cybVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                cybVar.W1 = true;
                cybVar.m1(true);
                cybVar.V1 = false;
                break;
            default:
                cybVar.Y0((xh1) obj);
                break;
        }
    }
}

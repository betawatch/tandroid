// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rzb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1c b;

    public /* synthetic */ rzb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        a1c a1cVar = this.b;
        switch (b) {
            case 0:
                a1cVar.p1 = ((Float) obj).floatValue();
                a1cVar.z0.invalidate();
                a1cVar.Y0();
                break;
            case 1:
                a1cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                a1cVar.W1 = true;
                a1cVar.n1(true);
                a1cVar.V1 = false;
                break;
            default:
                a1cVar.Z0((ii1) obj);
                break;
        }
    }
}

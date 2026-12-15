// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gzb implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0c b;

    public /* synthetic */ gzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        p0c p0cVar = this.b;
        switch (b) {
            case 0:
                p0cVar.p1 = ((Float) obj).floatValue();
                p0cVar.z0.invalidate();
                p0cVar.Y0();
                break;
            case 1:
                p0cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                p0cVar.W1 = true;
                p0cVar.n1(true);
                p0cVar.V1 = false;
                break;
            default:
                p0cVar.Z0((ii1) obj);
                break;
        }
    }
}

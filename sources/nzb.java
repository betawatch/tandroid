// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nzb implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0c b;

    public /* synthetic */ nzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        w0c w0cVar = this.b;
        switch (b) {
            case 0:
                w0cVar.p1 = ((Float) obj).floatValue();
                w0cVar.z0.invalidate();
                w0cVar.Y0();
                break;
            case 1:
                w0cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                w0cVar.W1 = true;
                w0cVar.n1(true);
                w0cVar.V1 = false;
                break;
            default:
                w0cVar.Z0((ii1) obj);
                break;
        }
    }
}

// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zyb b;

    public /* synthetic */ qxb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                zybVar.p1 = ((Float) obj).floatValue();
                zybVar.z0.invalidate();
                zybVar.Y0();
                break;
            case 1:
                zybVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                zybVar.W1 = true;
                zybVar.n1(true);
                zybVar.V1 = false;
                break;
            default:
                zybVar.Z0((fi1) obj);
                break;
        }
    }
}

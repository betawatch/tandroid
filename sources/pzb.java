// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pzb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ pzb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.p1 = ((Float) obj).floatValue();
                y0cVar.z0.invalidate();
                y0cVar.Y0();
                break;
            case 1:
                y0cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                y0cVar.W1 = true;
                y0cVar.n1(true);
                y0cVar.V1 = false;
                break;
            default:
                y0cVar.Z0((ii1) obj);
                break;
        }
    }
}

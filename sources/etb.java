// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class etb implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ etb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.p1 = ((Float) obj).floatValue();
                nubVar.z0.invalidate();
                nubVar.W0();
                break;
            case 1:
                nubVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                nubVar.W1 = true;
                nubVar.l1(true);
                nubVar.V1 = false;
                break;
            default:
                nubVar.X0((yg1) obj);
                break;
        }
    }
}

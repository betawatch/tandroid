// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class evb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nwb b;

    public /* synthetic */ evb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        nwb nwbVar = this.b;
        switch (b) {
            case 0:
                nwbVar.p1 = ((Float) obj).floatValue();
                nwbVar.z0.invalidate();
                nwbVar.X0();
                break;
            case 1:
                nwbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                nwbVar.W1 = true;
                nwbVar.m1(true);
                nwbVar.V1 = false;
                break;
            default:
                nwbVar.Y0((xh1) obj);
                break;
        }
    }
}

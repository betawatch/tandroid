// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

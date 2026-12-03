// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dvb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ dvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.p1 = ((Float) obj).floatValue();
                mwbVar.z0.invalidate();
                mwbVar.X0();
                break;
            case 1:
                mwbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                mwbVar.W1 = true;
                mwbVar.m1(true);
                mwbVar.V1 = false;
                break;
            default:
                mwbVar.Y0((yh1) obj);
                break;
        }
    }
}

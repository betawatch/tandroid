// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dvb implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ dvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // pic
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
                mwbVar.Y0((xh1) obj);
                break;
        }
    }
}

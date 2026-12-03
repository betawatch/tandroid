// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hzc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mzc b;

    public /* synthetic */ hzc(mzc mzcVar, byte b) {
        this.a = b;
        this.b = mzcVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                mzcVar.h0((pic) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    t31 I = b41.b0(mzcVar).I(R.raw.contact_check, of6.M0(2131742825, null), of6.M0(2131742823, null));
                    I.j = 5000;
                    I.j();
                    mzcVar.a.g3.O(true);
                    break;
                } else {
                    b41.b0(mzcVar).f0(str, false);
                    break;
                }
            default:
                mzcVar.e0((Boolean) obj);
                break;
        }
    }
}

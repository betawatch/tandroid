// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hwc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;

    public /* synthetic */ hwc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                mwcVar.h0((rfc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    v31 I = d41.b0(mwcVar).I(R.raw.contact_check, nd6.M0(2131742807, null), nd6.M0(2131742805, null));
                    I.j = 5000;
                    I.j();
                    mwcVar.a.g3.O(true);
                    break;
                } else {
                    d41.b0(mwcVar).f0(str, false);
                    break;
                }
            default:
                mwcVar.e0((Boolean) obj);
                break;
        }
    }
}

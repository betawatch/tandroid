// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nyc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ syc b;

    public /* synthetic */ nyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.h0((vhc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    h31 I = p31.b0(sycVar).I(R.raw.contact_check, ue6.M0(2131742826, null), ue6.M0(2131742824, null));
                    I.j = 5000;
                    I.j();
                    sycVar.a.g3.O(true);
                    break;
                } else {
                    p31.b0(sycVar).f0(str, false);
                    break;
                }
            default:
                sycVar.e0((Boolean) obj);
                break;
        }
    }
}

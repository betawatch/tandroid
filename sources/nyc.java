// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class myc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ryc b;

    public /* synthetic */ myc(ryc rycVar, byte b) {
        this.a = b;
        this.b = rycVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                rycVar.g0((shc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    h31 I = p31.b0(rycVar).I(R.raw.contact_check, ve6.M0(2131742831, null), ve6.M0(2131742829, null));
                    I.j = 5000;
                    I.j();
                    rycVar.a.g3.O(true);
                    break;
                } else {
                    p31.b0(rycVar).f0(str, false);
                    break;
                }
            default:
                rycVar.d0((Boolean) obj);
                break;
        }
    }
}

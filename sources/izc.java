// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class izc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;

    public /* synthetic */ izc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.h0((qic) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    t31 I = b41.b0(nzcVar).I(R.raw.contact_check, pf6.M0(2131742825, null), pf6.M0(2131742823, null));
                    I.j = 5000;
                    I.j();
                    nzcVar.a.g3.O(true);
                    break;
                } else {
                    b41.b0(nzcVar).f0(str, false);
                    break;
                }
            default:
                nzcVar.e0((Boolean) obj);
                break;
        }
    }
}

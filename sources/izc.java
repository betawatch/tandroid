// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                    u31 I = c41.b0(nzcVar).I(R.raw.contact_check, qf6.M0(2131742823, null), qf6.M0(2131742821, null));
                    I.j = 5000;
                    I.j();
                    nzcVar.a.g3.O(true);
                    break;
                } else {
                    c41.b0(nzcVar).f0(str, false);
                    break;
                }
            default:
                nzcVar.e0((Boolean) obj);
                break;
        }
    }
}

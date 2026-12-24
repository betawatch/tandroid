// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qgd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgd b;

    public /* synthetic */ qgd(wgd wgdVar, byte b) {
        this.a = b;
        this.b = wgdVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        wgd wgdVar = this.b;
        switch (b) {
            case 0:
                wgdVar.o0((kyc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    w51 I = d61.b0(wgdVar).I(R.raw.contact_check, xo6.M0(2131742629, null), xo6.M0(2131742627, null));
                    I.j = 5000;
                    I.j();
                    wgdVar.a.j3.O(true);
                    break;
                } else {
                    d61.b0(wgdVar).f0(str, false);
                    break;
                }
            default:
                wgdVar.l0((Boolean) obj);
                break;
        }
    }
}

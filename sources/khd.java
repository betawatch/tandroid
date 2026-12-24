// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class khd implements fyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thd b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ khd(thd thdVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = thdVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // fyc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final thd thdVar = this.b;
        switch (b) {
            case 0:
                final kyc kycVar = (kyc) obj3;
                final byte b2 = 0;
                this.c.u0(thdVar.f, thdVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? thdVar.u0() : null, null, thdVar.n, new kyc() { // from class: mhd
                    @Override // kyc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        kyc kycVar2 = kycVar;
                        thd thdVar2 = thdVar;
                        String str = (String) obj4;
                        thdVar2.getClass();
                        switch (b3) {
                            case 0:
                                kycVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                kycVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new jhd(thdVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final kyc kycVar2 = (kyc) obj3;
                final byte b3 = 1;
                this.c.u0(thdVar.f, thdVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? thdVar.u0() : null, null, thdVar.n, new kyc() { // from class: mhd
                    @Override // kyc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        kyc kycVar22 = kycVar2;
                        thd thdVar2 = thdVar;
                        String str2 = (String) obj4;
                        thdVar2.getClass();
                        switch (b32) {
                            case 0:
                                kycVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                kycVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new jhd(thdVar, (byte) 3));
                break;
        }
    }
}

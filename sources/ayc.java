// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ayc implements igc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ ayc(kyc kycVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // igc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final kyc kycVar = this.b;
        switch (b) {
            case 0:
                final ngc ngcVar = (ngc) obj3;
                final byte b2 = 0;
                this.c.q0(kycVar.f, kycVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? kycVar.m0() : null, null, kycVar.n, new ngc() { // from class: cyc
                    @Override // ngc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        ngc ngcVar2 = ngcVar;
                        kyc kycVar2 = kycVar;
                        String str = (String) obj4;
                        kycVar2.getClass();
                        switch (b3) {
                            case 0:
                                ngcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                ngcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new zxc(kycVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final ngc ngcVar2 = (ngc) obj3;
                final byte b3 = 1;
                this.c.q0(kycVar.f, kycVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? kycVar.m0() : null, null, kycVar.n, new ngc() { // from class: cyc
                    @Override // ngc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        ngc ngcVar22 = ngcVar2;
                        kyc kycVar2 = kycVar;
                        String str2 = (String) obj4;
                        kycVar2.getClass();
                        switch (b32) {
                            case 0:
                                ngcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                ngcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new zxc(kycVar, (byte) 3));
                break;
        }
    }
}

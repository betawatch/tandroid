// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cgd implements xwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgd b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ cgd(kgd kgdVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = kgdVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // xwc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final kgd kgdVar = this.b;
        switch (b) {
            case 0:
                final cxc cxcVar = (cxc) obj3;
                final byte b2 = 0;
                this.c.u0(kgdVar.f, kgdVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? kgdVar.v0() : null, null, kgdVar.n, new cxc() { // from class: egd
                    @Override // cxc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        cxc cxcVar2 = cxcVar;
                        kgd kgdVar2 = kgdVar;
                        String str = (String) obj4;
                        kgdVar2.getClass();
                        switch (b3) {
                            case 0:
                                cxcVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                cxcVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new bgd(kgdVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final cxc cxcVar2 = (cxc) obj3;
                final byte b3 = 1;
                this.c.u0(kgdVar.f, kgdVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? kgdVar.v0() : null, null, kgdVar.n, new cxc() { // from class: egd
                    @Override // cxc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        cxc cxcVar22 = cxcVar2;
                        kgd kgdVar2 = kgdVar;
                        String str2 = (String) obj4;
                        kgdVar2.getClass();
                        switch (b32) {
                            case 0:
                                cxcVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                cxcVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new bgd(kgdVar, (byte) 3));
                break;
        }
    }
}

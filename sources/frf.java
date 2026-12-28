// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class frf implements y7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrf b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ frf(nrf nrfVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = nrfVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // y7f
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final nrf nrfVar = this.b;
        switch (b) {
            case 0:
                final d8f d8fVar = (d8f) obj3;
                final byte b2 = 0;
                this.c.u0(nrfVar.f, nrfVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? nrfVar.v0() : null, null, nrfVar.n, new d8f() { // from class: hrf
                    @Override // d8f
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        d8f d8fVar2 = d8fVar;
                        nrf nrfVar2 = nrfVar;
                        String str = (String) obj4;
                        nrfVar2.getClass();
                        switch (b3) {
                            case 0:
                                d8fVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                d8fVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new erf(nrfVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final d8f d8fVar2 = (d8f) obj3;
                final byte b3 = 1;
                this.c.u0(nrfVar.f, nrfVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? nrfVar.v0() : null, null, nrfVar.n, new d8f() { // from class: hrf
                    @Override // d8f
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        d8f d8fVar22 = d8fVar2;
                        nrf nrfVar2 = nrfVar;
                        String str2 = (String) obj4;
                        nrfVar2.getClass();
                        switch (b32) {
                            case 0:
                                d8fVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                d8fVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new erf(nrfVar, (byte) 3));
                break;
        }
    }
}

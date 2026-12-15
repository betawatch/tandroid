// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4d implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ l4d(t4d t4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = t4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // smc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final t4d t4dVar = this.b;
        switch (b) {
            case 0:
                final xmc xmcVar = (xmc) obj3;
                final byte b2 = 0;
                this.c.r0(t4dVar.f, t4dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? t4dVar.o0() : null, null, t4dVar.n, new xmc() { // from class: n4d
                    @Override // xmc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        xmc xmcVar2 = xmcVar;
                        t4d t4dVar2 = t4dVar;
                        String str = (String) obj4;
                        t4dVar2.getClass();
                        switch (b3) {
                            case 0:
                                xmcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                xmcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new k4d(t4dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final xmc xmcVar2 = (xmc) obj3;
                final byte b3 = 1;
                this.c.r0(t4dVar.f, t4dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? t4dVar.o0() : null, null, t4dVar.n, new xmc() { // from class: n4d
                    @Override // xmc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        xmc xmcVar22 = xmcVar2;
                        t4d t4dVar2 = t4dVar;
                        String str2 = (String) obj4;
                        t4dVar2.getClass();
                        switch (b32) {
                            case 0:
                                xmcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                xmcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new k4d(t4dVar, (byte) 3));
                break;
        }
    }
}

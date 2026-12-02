// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gzc implements qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pzc b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ gzc(pzc pzcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = pzcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // qhc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final pzc pzcVar = this.b;
        switch (b) {
            case 0:
                final vhc vhcVar = (vhc) obj3;
                final byte b2 = 0;
                this.c.q0(pzcVar.f, pzcVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? pzcVar.n0() : null, null, pzcVar.n, new vhc() { // from class: izc
                    @Override // vhc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        vhc vhcVar2 = vhcVar;
                        pzc pzcVar2 = pzcVar;
                        String str = (String) obj4;
                        pzcVar2.getClass();
                        switch (b3) {
                            case 0:
                                vhcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                vhcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new fzc(pzcVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final vhc vhcVar2 = (vhc) obj3;
                final byte b3 = 1;
                this.c.q0(pzcVar.f, pzcVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? pzcVar.n0() : null, null, pzcVar.n, new vhc() { // from class: izc
                    @Override // vhc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        vhc vhcVar22 = vhcVar2;
                        pzc pzcVar2 = pzcVar;
                        String str2 = (String) obj4;
                        pzcVar2.getClass();
                        switch (b32) {
                            case 0:
                                vhcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                vhcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new fzc(pzcVar, (byte) 3));
                break;
        }
    }
}

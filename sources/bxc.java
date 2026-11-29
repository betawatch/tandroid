// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bxc implements mfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxc b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ bxc(jxc jxcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = jxcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // mfc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final jxc jxcVar = this.b;
        switch (b) {
            case 0:
                final rfc rfcVar = (rfc) obj3;
                final byte b2 = 0;
                this.c.n0(jxcVar.f, jxcVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? jxcVar.n0() : null, null, jxcVar.n, new rfc() { // from class: dxc
                    @Override // rfc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        rfc rfcVar2 = rfcVar;
                        jxc jxcVar2 = jxcVar;
                        String str = (String) obj4;
                        jxcVar2.getClass();
                        switch (b3) {
                            case 0:
                                rfcVar2.a(str);
                                if (!c.K(str) && str == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                rfcVar2.a(str);
                                if (!c.K(str) && str == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new axc(jxcVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final rfc rfcVar2 = (rfc) obj3;
                final byte b3 = 1;
                this.c.n0(jxcVar.f, jxcVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? jxcVar.n0() : null, null, jxcVar.n, new rfc() { // from class: dxc
                    @Override // rfc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        rfc rfcVar22 = rfcVar2;
                        jxc jxcVar2 = jxcVar;
                        String str2 = (String) obj4;
                        jxcVar2.getClass();
                        switch (b32) {
                            case 0:
                                rfcVar22.a(str2);
                                if (!c.K(str2) && str2 == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                rfcVar22.a(str2);
                                if (!c.K(str2) && str2 == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new axc(jxcVar, (byte) 3));
                break;
        }
    }
}

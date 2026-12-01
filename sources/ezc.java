// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ezc implements nhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ ezc(nzc nzcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // nhc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final nzc nzcVar = this.b;
        switch (b) {
            case 0:
                final shc shcVar = (shc) obj3;
                final byte b2 = 0;
                this.c.q0(nzcVar.f, nzcVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? nzcVar.m0() : null, null, nzcVar.n, new shc() { // from class: gzc
                    @Override // shc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        shc shcVar2 = shcVar;
                        nzc nzcVar2 = nzcVar;
                        String str = (String) obj4;
                        nzcVar2.getClass();
                        switch (b3) {
                            case 0:
                                shcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                shcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new dzc(nzcVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final shc shcVar2 = (shc) obj3;
                final byte b3 = 1;
                this.c.q0(nzcVar.f, nzcVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? nzcVar.m0() : null, null, nzcVar.n, new shc() { // from class: gzc
                    @Override // shc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        shc shcVar22 = shcVar2;
                        nzc nzcVar2 = nzcVar;
                        String str2 = (String) obj4;
                        nzcVar2.getClass();
                        switch (b32) {
                            case 0:
                                shcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                shcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new dzc(nzcVar, (byte) 3));
                break;
        }
    }
}

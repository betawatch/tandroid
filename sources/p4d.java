// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p4d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ p4d(x4d x4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = x4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // xmc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final x4d x4dVar = this.b;
        switch (b) {
            case 0:
                final cnc cncVar = (cnc) obj3;
                final byte b2 = 0;
                this.c.r0(x4dVar.f, x4dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? x4dVar.o0() : null, null, x4dVar.n, new cnc() { // from class: r4d
                    @Override // cnc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        cnc cncVar2 = cncVar;
                        x4d x4dVar2 = x4dVar;
                        String str = (String) obj4;
                        x4dVar2.getClass();
                        switch (b3) {
                            case 0:
                                cncVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                cncVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new o4d(x4dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final cnc cncVar2 = (cnc) obj3;
                final byte b3 = 1;
                this.c.r0(x4dVar.f, x4dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? x4dVar.o0() : null, null, x4dVar.n, new cnc() { // from class: r4d
                    @Override // cnc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        cnc cncVar22 = cncVar2;
                        x4d x4dVar2 = x4dVar;
                        String str2 = (String) obj4;
                        x4dVar2.getClass();
                        switch (b32) {
                            case 0:
                                cncVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                cncVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new o4d(x4dVar, (byte) 3));
                break;
        }
    }
}

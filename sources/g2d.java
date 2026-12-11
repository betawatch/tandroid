// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g2d implements skc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ g2d(p2d p2dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = p2dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // skc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final p2d p2dVar = this.b;
        switch (b) {
            case 0:
                final xkc xkcVar = (xkc) obj3;
                final byte b2 = 0;
                this.c.q0(p2dVar.f, p2dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? p2dVar.o0() : null, null, p2dVar.n, new xkc() { // from class: i2d
                    @Override // xkc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        xkc xkcVar2 = xkcVar;
                        p2d p2dVar2 = p2dVar;
                        String str = (String) obj4;
                        p2dVar2.getClass();
                        switch (b3) {
                            case 0:
                                xkcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                xkcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new f2d(p2dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final xkc xkcVar2 = (xkc) obj3;
                final byte b3 = 1;
                this.c.q0(p2dVar.f, p2dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? p2dVar.o0() : null, null, p2dVar.n, new xkc() { // from class: i2d
                    @Override // xkc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        xkc xkcVar22 = xkcVar2;
                        p2d p2dVar2 = p2dVar;
                        String str2 = (String) obj4;
                        p2dVar2.getClass();
                        switch (b32) {
                            case 0:
                                xkcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                xkcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new f2d(p2dVar, (byte) 3));
                break;
        }
    }
}

// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p1d implements akc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ p1d(x1d x1dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = x1dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // akc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final x1d x1dVar = this.b;
        switch (b) {
            case 0:
                final fkc fkcVar = (fkc) obj3;
                final byte b2 = 0;
                this.c.q0(x1dVar.f, x1dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? x1dVar.n0() : null, null, x1dVar.n, new fkc() { // from class: r1d
                    @Override // fkc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        fkc fkcVar2 = fkcVar;
                        x1d x1dVar2 = x1dVar;
                        String str = (String) obj4;
                        x1dVar2.getClass();
                        switch (b3) {
                            case 0:
                                fkcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                fkcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new o1d(x1dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final fkc fkcVar2 = (fkc) obj3;
                final byte b3 = 1;
                this.c.q0(x1dVar.f, x1dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? x1dVar.n0() : null, null, x1dVar.n, new fkc() { // from class: r1d
                    @Override // fkc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        fkc fkcVar22 = fkcVar2;
                        x1d x1dVar2 = x1dVar;
                        String str2 = (String) obj4;
                        x1dVar2.getClass();
                        switch (b32) {
                            case 0:
                                fkcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                fkcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new o1d(x1dVar, (byte) 3));
                break;
        }
    }
}

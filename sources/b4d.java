// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b4d implements lmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ b4d(j4d j4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = j4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // lmc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final j4d j4dVar = this.b;
        switch (b) {
            case 0:
                final qmc qmcVar = (qmc) obj3;
                final byte b2 = 0;
                this.c.r0(j4dVar.f, j4dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? j4dVar.o0() : null, null, j4dVar.n, new qmc() { // from class: d4d
                    @Override // qmc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        qmc qmcVar2 = qmcVar;
                        j4d j4dVar2 = j4dVar;
                        String str = (String) obj4;
                        j4dVar2.getClass();
                        switch (b3) {
                            case 0:
                                qmcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                qmcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new a4d(j4dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final qmc qmcVar2 = (qmc) obj3;
                final byte b3 = 1;
                this.c.r0(j4dVar.f, j4dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? j4dVar.o0() : null, null, j4dVar.n, new qmc() { // from class: d4d
                    @Override // qmc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        qmc qmcVar22 = qmcVar2;
                        j4d j4dVar2 = j4dVar;
                        String str2 = (String) obj4;
                        j4dVar2.getClass();
                        switch (b32) {
                            case 0:
                                qmcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                qmcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new a4d(j4dVar, (byte) 3));
                break;
        }
    }
}

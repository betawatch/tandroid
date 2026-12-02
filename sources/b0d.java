// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b0d implements lic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k0d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ b0d(k0d k0dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = k0dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // lic
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final k0d k0dVar = this.b;
        switch (b) {
            case 0:
                final qic qicVar = (qic) obj3;
                final byte b2 = 0;
                this.c.q0(k0dVar.f, k0dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? k0dVar.n0() : null, null, k0dVar.n, new qic() { // from class: d0d
                    @Override // qic
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        qic qicVar2 = qicVar;
                        k0d k0dVar2 = k0dVar;
                        String str = (String) obj4;
                        k0dVar2.getClass();
                        switch (b3) {
                            case 0:
                                qicVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                qicVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new a0d(k0dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final qic qicVar2 = (qic) obj3;
                final byte b3 = 1;
                this.c.q0(k0dVar.f, k0dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? k0dVar.n0() : null, null, k0dVar.n, new qic() { // from class: d0d
                    @Override // qic
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        qic qicVar22 = qicVar2;
                        k0d k0dVar2 = k0dVar;
                        String str2 = (String) obj4;
                        k0dVar2.getClass();
                        switch (b32) {
                            case 0:
                                qicVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                qicVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new a0d(k0dVar, (byte) 3));
                break;
        }
    }
}

// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s0f implements lhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1f b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ s0f(c1f c1fVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = c1fVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // lhe
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final c1f c1fVar = this.b;
        switch (b) {
            case 0:
                final qhe qheVar = (qhe) obj3;
                final byte b2 = 0;
                this.c.u0(c1fVar.f, c1fVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? c1fVar.v0() : null, null, c1fVar.n, new qhe() { // from class: u0f
                    @Override // qhe
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        qhe qheVar2 = qheVar;
                        c1f c1fVar2 = c1fVar;
                        String str = (String) obj4;
                        c1fVar2.getClass();
                        switch (b3) {
                            case 0:
                                qheVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                qheVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new r0f(c1fVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final qhe qheVar2 = (qhe) obj3;
                final byte b3 = 1;
                this.c.u0(c1fVar.f, c1fVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? c1fVar.v0() : null, null, c1fVar.n, new qhe() { // from class: u0f
                    @Override // qhe
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        qhe qheVar22 = qheVar2;
                        c1f c1fVar2 = c1fVar;
                        String str2 = (String) obj4;
                        c1fVar2.getClass();
                        switch (b32) {
                            case 0:
                                qheVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                qheVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new r0f(c1fVar, (byte) 3));
                break;
        }
    }
}

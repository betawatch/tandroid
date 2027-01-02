// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2g implements sjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3g b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ t2g(b3g b3gVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = b3gVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // sjf
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final b3g b3gVar = this.b;
        switch (b) {
            case 0:
                final xjf xjfVar = (xjf) obj3;
                final byte b2 = 0;
                this.c.u0(b3gVar.f, b3gVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? b3gVar.v0() : null, null, b3gVar.n, new xjf() { // from class: v2g
                    @Override // xjf
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        xjf xjfVar2 = xjfVar;
                        b3g b3gVar2 = b3gVar;
                        String str = (String) obj4;
                        b3gVar2.getClass();
                        switch (b3) {
                            case 0:
                                xjfVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    b3gVar2.fragmentView.postDelayed(new p2g(b3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                xjfVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    b3gVar2.fragmentView.postDelayed(new p2g(b3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new s2g(b3gVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final xjf xjfVar2 = (xjf) obj3;
                final byte b3 = 1;
                this.c.u0(b3gVar.f, b3gVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? b3gVar.v0() : null, null, b3gVar.n, new xjf() { // from class: v2g
                    @Override // xjf
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        xjf xjfVar22 = xjfVar2;
                        b3g b3gVar2 = b3gVar;
                        String str2 = (String) obj4;
                        b3gVar2.getClass();
                        switch (b32) {
                            case 0:
                                xjfVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    b3gVar2.fragmentView.postDelayed(new p2g(b3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                xjfVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    b3gVar2.fragmentView.postDelayed(new p2g(b3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new s2g(b3gVar, (byte) 3));
                break;
        }
    }
}

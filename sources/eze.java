// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eze implements zfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nze b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ eze(nze nzeVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = nzeVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // zfe
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final nze nzeVar = this.b;
        switch (b) {
            case 0:
                final ege egeVar = (ege) obj3;
                final byte b2 = 0;
                this.c.u0(nzeVar.f, nzeVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? nzeVar.v0() : null, null, nzeVar.n, new ege() { // from class: gze
                    @Override // ege
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        ege egeVar2 = egeVar;
                        nze nzeVar2 = nzeVar;
                        String str = (String) obj4;
                        nzeVar2.getClass();
                        switch (b3) {
                            case 0:
                                egeVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    nzeVar2.fragmentView.postDelayed(new aze(nzeVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                egeVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    nzeVar2.fragmentView.postDelayed(new aze(nzeVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new dze(nzeVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final ege egeVar2 = (ege) obj3;
                final byte b3 = 1;
                this.c.u0(nzeVar.f, nzeVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? nzeVar.v0() : null, null, nzeVar.n, new ege() { // from class: gze
                    @Override // ege
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        ege egeVar22 = egeVar2;
                        nze nzeVar2 = nzeVar;
                        String str2 = (String) obj4;
                        nzeVar2.getClass();
                        switch (b32) {
                            case 0:
                                egeVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    nzeVar2.fragmentView.postDelayed(new aze(nzeVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                egeVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    nzeVar2.fragmentView.postDelayed(new aze(nzeVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new dze(nzeVar, (byte) 3));
                break;
        }
    }
}

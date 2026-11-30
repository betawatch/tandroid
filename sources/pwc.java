// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pwc implements bfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zwc b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ pwc(zwc zwcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = zwcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // bfc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final zwc zwcVar = this.b;
        switch (b) {
            case 0:
                final gfc gfcVar = (gfc) obj3;
                final byte b2 = 0;
                this.c.n0(zwcVar.f, zwcVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? zwcVar.l0() : null, null, zwcVar.n, new gfc() { // from class: rwc
                    @Override // gfc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        gfc gfcVar2 = gfcVar;
                        zwc zwcVar2 = zwcVar;
                        String str = (String) obj4;
                        zwcVar2.getClass();
                        switch (b3) {
                            case 0:
                                gfcVar2.a(str);
                                if (!c.K(str) && str == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                gfcVar2.a(str);
                                if (!c.K(str) && str == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new owc(zwcVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final gfc gfcVar2 = (gfc) obj3;
                final byte b3 = 1;
                this.c.n0(zwcVar.f, zwcVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? zwcVar.l0() : null, null, zwcVar.n, new gfc() { // from class: rwc
                    @Override // gfc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        gfc gfcVar22 = gfcVar2;
                        zwc zwcVar2 = zwcVar;
                        String str2 = (String) obj4;
                        zwcVar2.getClass();
                        switch (b32) {
                            case 0:
                                gfcVar22.a(str2);
                                if (!c.K(str2) && str2 == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                gfcVar22.a(str2);
                                if (!c.K(str2) && str2 == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new owc(zwcVar, (byte) 3));
                break;
        }
    }
}

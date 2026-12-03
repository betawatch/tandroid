// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a0d implements kic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j0d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ a0d(j0d j0dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = j0dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // kic
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final j0d j0dVar = this.b;
        switch (b) {
            case 0:
                final pic picVar = (pic) obj3;
                final byte b2 = 0;
                this.c.q0(j0dVar.f, j0dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? j0dVar.n0() : null, null, j0dVar.n, new pic() { // from class: c0d
                    @Override // pic
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        pic picVar2 = picVar;
                        j0d j0dVar2 = j0dVar;
                        String str = (String) obj4;
                        j0dVar2.getClass();
                        switch (b3) {
                            case 0:
                                picVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                picVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new zzc(j0dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final pic picVar2 = (pic) obj3;
                final byte b3 = 1;
                this.c.q0(j0dVar.f, j0dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? j0dVar.n0() : null, null, j0dVar.n, new pic() { // from class: c0d
                    @Override // pic
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        pic picVar22 = picVar2;
                        j0d j0dVar2 = j0dVar;
                        String str2 = (String) obj4;
                        j0dVar2.getClass();
                        switch (b32) {
                            case 0:
                                picVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                picVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new zzc(j0dVar, (byte) 3));
                break;
        }
    }
}

// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n4d implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ n4d(v4d v4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = v4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // umc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final v4d v4dVar = this.b;
        switch (b) {
            case 0:
                final zmc zmcVar = (zmc) obj3;
                final byte b2 = 0;
                this.c.r0(v4dVar.f, v4dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? v4dVar.o0() : null, null, v4dVar.n, new zmc() { // from class: p4d
                    @Override // zmc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        zmc zmcVar2 = zmcVar;
                        v4d v4dVar2 = v4dVar;
                        String str = (String) obj4;
                        v4dVar2.getClass();
                        switch (b3) {
                            case 0:
                                zmcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                zmcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new m4d(v4dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final zmc zmcVar2 = (zmc) obj3;
                final byte b3 = 1;
                this.c.r0(v4dVar.f, v4dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? v4dVar.o0() : null, null, v4dVar.n, new zmc() { // from class: p4d
                    @Override // zmc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        zmc zmcVar22 = zmcVar2;
                        v4d v4dVar2 = v4dVar;
                        String str2 = (String) obj4;
                        v4dVar2.getClass();
                        switch (b32) {
                            case 0:
                                zmcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                zmcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new m4d(v4dVar, (byte) 3));
                break;
        }
    }
}

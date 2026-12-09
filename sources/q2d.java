// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q2d implements blc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ q2d(a3d a3dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = a3dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // blc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final a3d a3dVar = this.b;
        switch (b) {
            case 0:
                final glc glcVar = (glc) obj3;
                final byte b2 = 0;
                this.c.q0(a3dVar.f, a3dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? a3dVar.n0() : null, null, a3dVar.n, new glc() { // from class: s2d
                    @Override // glc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        glc glcVar2 = glcVar;
                        a3d a3dVar2 = a3dVar;
                        String str = (String) obj4;
                        a3dVar2.getClass();
                        switch (b3) {
                            case 0:
                                glcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                glcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new p2d(a3dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final glc glcVar2 = (glc) obj3;
                final byte b3 = 1;
                this.c.q0(a3dVar.f, a3dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? a3dVar.n0() : null, null, a3dVar.n, new glc() { // from class: s2d
                    @Override // glc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        glc glcVar22 = glcVar2;
                        a3d a3dVar2 = a3dVar;
                        String str2 = (String) obj4;
                        a3dVar2.getClass();
                        switch (b32) {
                            case 0:
                                glcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                glcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new p2d(a3dVar, (byte) 3));
                break;
        }
    }
}

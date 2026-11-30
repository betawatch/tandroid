// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oyc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ syc b;

    public /* synthetic */ oyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.e0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!sycVar.isFinished && (l7Var = sycVar.O) != null) {
                    if (user != null) {
                        hl.u1(l7Var);
                        sycVar.l0(null, user);
                        break;
                    } else {
                        hl.d3(new pyc(sycVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}

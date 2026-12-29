// default package

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab1 b;
    public final /* synthetic */ ze c;
    public final /* synthetic */ HashSet d;
    public final /* synthetic */ a7c e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ ha1(ab1 ab1Var, ze zeVar, HashSet hashSet, a7c a7cVar, boolean z, byte b) {
        this.a = b;
        this.b = ab1Var;
        this.c = zeVar;
        this.d = hashSet;
        this.e = a7cVar;
        this.f = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ab1 ab1Var = this.b;
                ab1Var.getClass();
                final byte b = 0;
                final ze zeVar = this.c;
                final HashSet hashSet = this.d;
                final a7c a7cVar = this.e;
                final boolean z = this.f;
                nm.h3(new Runnable() { // from class: ka1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                ab1Var.q0(zeVar, tLObject, hashSet, a7cVar, z, tL_error);
                                break;
                            default:
                                ab1Var.p0(zeVar, tLObject, hashSet, a7cVar, z, tL_error);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ab1 ab1Var2 = this.b;
                final ze zeVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final a7c a7cVar2 = this.e;
                final boolean z2 = this.f;
                nm.h3(new Runnable() { // from class: ka1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                ab1Var2.q0(zeVar2, tLObject, hashSet2, a7cVar2, z2, tL_error);
                                break;
                            default:
                                ab1Var2.p0(zeVar2, tLObject, hashSet2, a7cVar2, z2, tL_error);
                                break;
                        }
                    }
                });
                break;
        }
    }
}

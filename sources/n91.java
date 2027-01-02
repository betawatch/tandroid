// default package

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa1 b;
    public final /* synthetic */ bf c;
    public final /* synthetic */ HashSet d;
    public final /* synthetic */ l0c e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ n91(fa1 fa1Var, bf bfVar, HashSet hashSet, l0c l0cVar, boolean z, byte b) {
        this.a = b;
        this.b = fa1Var;
        this.c = bfVar;
        this.d = hashSet;
        this.e = l0cVar;
        this.f = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        switch (this.a) {
            case 0:
                final fa1 fa1Var = this.b;
                fa1Var.getClass();
                final byte b = 0;
                final bf bfVar = this.c;
                final HashSet hashSet = this.d;
                final l0c l0cVar = this.e;
                final boolean z = this.f;
                pm.h3(new Runnable() { // from class: p91
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                fa1Var.p0(bfVar, tLObject, hashSet, l0cVar, z, bvbVar);
                                break;
                            default:
                                fa1Var.n0(bfVar, tLObject, hashSet, l0cVar, z, bvbVar);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final fa1 fa1Var2 = this.b;
                final bf bfVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final l0c l0cVar2 = this.e;
                final boolean z2 = this.f;
                pm.h3(new Runnable() { // from class: p91
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                fa1Var2.p0(bfVar2, tLObject, hashSet2, l0cVar2, z2, bvbVar);
                                break;
                            default:
                                fa1Var2.n0(bfVar2, tLObject, hashSet2, l0cVar2, z2, bvbVar);
                                break;
                        }
                    }
                });
                break;
        }
    }
}

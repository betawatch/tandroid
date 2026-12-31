// default package

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la1 b;
    public final /* synthetic */ bf c;
    public final /* synthetic */ HashSet d;
    public final /* synthetic */ e2c e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ t91(la1 la1Var, bf bfVar, HashSet hashSet, e2c e2cVar, boolean z, byte b) {
        this.a = b;
        this.b = la1Var;
        this.c = bfVar;
        this.d = hashSet;
        this.e = e2cVar;
        this.f = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final la1 la1Var = this.b;
                la1Var.getClass();
                final byte b = 0;
                final bf bfVar = this.c;
                final HashSet hashSet = this.d;
                final e2c e2cVar = this.e;
                final boolean z = this.f;
                pm.h3(new Runnable() { // from class: v91
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                la1Var.p0(bfVar, tLObject, hashSet, e2cVar, z, jxbVar);
                                break;
                            default:
                                la1Var.o0(bfVar, tLObject, hashSet, e2cVar, z, jxbVar);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final la1 la1Var2 = this.b;
                final bf bfVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final e2c e2cVar2 = this.e;
                final boolean z2 = this.f;
                pm.h3(new Runnable() { // from class: v91
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                la1Var2.p0(bfVar2, tLObject, hashSet2, e2cVar2, z2, jxbVar);
                                break;
                            default:
                                la1Var2.o0(bfVar2, tLObject, hashSet2, e2cVar2, z2, jxbVar);
                                break;
                        }
                    }
                });
                break;
        }
    }
}

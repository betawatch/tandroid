// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qj1 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj1(Object obj, Object obj2, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                qj1 qj1Var = new qj1((vp4) obj3, (sj1) obj2, dz2Var, (byte) 0);
                qj1Var.c = obj;
                return qj1Var;
            default:
                qj1 qj1Var2 = new qj1((va3) obj3, (rv4) obj2, dz2Var, (byte) 1);
                qj1Var2.c = obj;
                return qj1Var2;
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((qj1) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        zz2 zz2Var = zz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                mhc mhcVar = mhc.a;
                if (!z) {
                    w6f.b(obj);
                    yz2 yz2Var = (yz2) this.c;
                    vp4 vp4Var = (vp4) obj3;
                    sj1 sj1Var = (sj1) obj2;
                    qz2 qz2Var = sj1Var.a;
                    int i = sj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = sj1Var.c;
                    rv4 rj1Var = new rj1(sj1Var, null, (byte) 0);
                    kw8 kw8Var = new kw8(ume.b(yz2Var, qz2Var), t4e.a(i, g21Var, 4));
                    kw8Var.R(b03.b, kw8Var, rj1Var);
                    this.b = true;
                    Object a = mve.a(vp4Var, kw8Var, true, this);
                    if (a != zz2Var) {
                        a = mhcVar;
                    }
                    if (a == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (!z) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                return mhcVar;
            default:
                va3 va3Var = (va3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    w6f.b(obj);
                    yz2 yz2Var2 = (yz2) this.c;
                    ur2 a2 = m7e.a();
                    r87 r87Var = new r87((rv4) obj2, a2, va3Var.h.A(), yz2Var2.c());
                    mga mgaVar = va3Var.l;
                    Object d = ((i21) mgaVar.d).d(r87Var);
                    if (d instanceof wk1) {
                        Throwable th = ((wk1) d).a;
                        if (th == null) {
                            throw new tl2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof xk1)) {
                        if (((AtomicInteger) ((xhd) mgaVar.e).a).getAndIncrement() == 0) {
                            q3e.b((yz2) mgaVar.b, new om4(mgaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == zz2Var ? zz2Var : h;
                    }
                    xpb.d("Check failed.");
                } else {
                    if (z2) {
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

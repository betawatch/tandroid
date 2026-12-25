// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kl1 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl1(Object obj, Object obj2, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                kl1 kl1Var = new kl1((hv4) obj3, (ml1) obj2, v13Var, (byte) 0);
                kl1Var.c = obj;
                return kl1Var;
            default:
                kl1 kl1Var2 = new kl1((rd3) obj3, (o15) obj2, v13Var, (byte) 1);
                kl1Var2.c = obj;
                return kl1Var2;
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((kl1) create(q23Var, v13Var)).invokeSuspend(etcVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        r23 r23Var = r23.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                etc etcVar = etc.a;
                if (!z) {
                    blf.b(obj);
                    q23 q23Var = (q23) this.c;
                    hv4 hv4Var = (hv4) obj3;
                    ml1 ml1Var = (ml1) obj2;
                    i23 i23Var = ml1Var.a;
                    int i = ml1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    w31 w31Var = ml1Var.c;
                    o15 ll1Var = new ll1(ml1Var, null, (byte) 0);
                    y49 y49Var = new y49(w1f.b(q23Var, i23Var), dje.a(i, w31Var, 4));
                    y49Var.R(t23.b, y49Var, ll1Var);
                    this.b = true;
                    Object a = baf.a(hv4Var, y49Var, true, this);
                    if (a != r23Var) {
                        a = etcVar;
                    }
                    if (a == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (!z) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etcVar;
            default:
                rd3 rd3Var = (rd3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    blf.b(obj);
                    q23 q23Var2 = (q23) this.c;
                    mu2 a2 = m0f.a();
                    gg7 gg7Var = new gg7((o15) obj2, a2, rd3Var.h.a0(), q23Var2.c());
                    fld fldVar = rd3Var.l;
                    Object d = ((y31) fldVar.d).d(gg7Var);
                    if (d instanceof rm1) {
                        Throwable th = ((rm1) d).a;
                        if (th == null) {
                            throw new jo2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof sm1)) {
                        if (((AtomicInteger) ((wvd) fldVar.e).b).getAndIncrement() == 0) {
                            the.b((q23) fldVar.b, new bs4(fldVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == r23Var ? r23Var : h;
                    }
                    qac.g("Check failed.");
                } else {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qj1 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj1(Object obj, Object obj2, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                qj1 qj1Var = new qj1((kq4) obj3, (sj1) obj2, nz2Var, (byte) 0);
                qj1Var.c = obj;
                return qj1Var;
            default:
                qj1 qj1Var2 = new qj1((eb3) obj3, (ow4) obj2, nz2Var, (byte) 1);
                qj1Var2.c = obj;
                return qj1Var2;
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((qj1) create(i03Var, nz2Var)).invokeSuspend(emcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        j03 j03Var = j03.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                emc emcVar = emc.a;
                if (!z) {
                    jcf.b(obj);
                    i03 i03Var = (i03) this.c;
                    kq4 kq4Var = (kq4) obj3;
                    sj1 sj1Var = (sj1) obj2;
                    a03 a03Var = sj1Var.a;
                    int i = sj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    d21 d21Var = sj1Var.c;
                    ow4 rj1Var = new rj1(sj1Var, null, (byte) 0);
                    fz8 fz8Var = new fz8(ese.b(i03Var, a03Var), aae.a(i, d21Var, 4));
                    fz8Var.R(l03.b, fz8Var, rj1Var);
                    this.b = true;
                    Object a = m0f.a(kq4Var, fz8Var, true, this);
                    if (a != j03Var) {
                        a = emcVar;
                    }
                    if (a == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (!z) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jcf.b(obj);
                }
                return emcVar;
            default:
                eb3 eb3Var = (eb3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    jcf.b(obj);
                    i03 i03Var2 = (i03) this.c;
                    es2 a2 = uce.a();
                    ua7 ua7Var = new ua7((ow4) obj2, a2, eb3Var.h.P(), i03Var2.c());
                    yja yjaVar = eb3Var.l;
                    Object d = ((f21) yjaVar.d).d(ua7Var);
                    if (d instanceof wk1) {
                        Throwable th = ((wk1) d).a;
                        if (th == null) {
                            throw new fm2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof xk1)) {
                        if (((AtomicInteger) ((mnd) yjaVar.e).b).getAndIncrement() == 0) {
                            y8e.b((i03) yjaVar.b, new zm4(yjaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == j03Var ? j03Var : h;
                    }
                    cub.b("Check failed.");
                } else {
                    if (z2) {
                        jcf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

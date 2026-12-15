// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tj1 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj1(Object obj, Object obj2, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                tj1 tj1Var = new tj1((lq4) obj3, (vj1) obj2, qz2Var, (byte) 0);
                tj1Var.c = obj;
                return tj1Var;
            default:
                tj1 tj1Var2 = new tj1((jb3) obj3, (hw4) obj2, qz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((tj1) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        m03 m03Var = m03.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                ojc ojcVar = ojc.a;
                if (!z) {
                    c9f.b(obj);
                    l03 l03Var = (l03) this.c;
                    lq4 lq4Var = (lq4) obj3;
                    vj1 vj1Var = (vj1) obj2;
                    d03 d03Var = vj1Var.a;
                    int i = vj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = vj1Var.c;
                    hw4 uj1Var = new uj1(vj1Var, null, (byte) 0);
                    ox8 ox8Var = new ox8(fpe.b(l03Var, d03Var), x6e.a(i, g21Var, 4));
                    ox8Var.R(o03.b, ox8Var, uj1Var);
                    this.b = true;
                    Object a = uxe.a(lq4Var, ox8Var, true, this);
                    if (a != m03Var) {
                        a = ojcVar;
                    }
                    if (a == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                return ojcVar;
            default:
                jb3 jb3Var = (jb3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    c9f.b(obj);
                    l03 l03Var2 = (l03) this.c;
                    gs2 a2 = w9e.a();
                    q97 q97Var = new q97((hw4) obj2, a2, jb3Var.h.Q(), l03Var2.c());
                    aia aiaVar = jb3Var.l;
                    Object d = ((i21) aiaVar.d).d(q97Var);
                    if (d instanceof zk1) {
                        Throwable th = ((zk1) d).a;
                        if (th == null) {
                            throw new fm2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof al1)) {
                        if (((AtomicInteger) ((ckd) aiaVar.e).a).getAndIncrement() == 0) {
                            u5e.b((l03) aiaVar.b, new fn4(aiaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == m03Var ? m03Var : h;
                    }
                    trb.b("Check failed.");
                } else {
                    if (z2) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

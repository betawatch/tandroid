// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tj1 extends spb implements ew4 {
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
                tj1 tj1Var = new tj1((iq4) obj3, (vj1) obj2, qz2Var, (byte) 0);
                tj1Var.c = obj;
                return tj1Var;
            default:
                tj1 tj1Var2 = new tj1((jb3) obj3, (ew4) obj2, qz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((tj1) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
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
                fjc fjcVar = fjc.a;
                if (!z) {
                    q8f.b(obj);
                    l03 l03Var = (l03) this.c;
                    iq4 iq4Var = (iq4) obj3;
                    vj1 vj1Var = (vj1) obj2;
                    d03 d03Var = vj1Var.a;
                    int i = vj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = vj1Var.c;
                    ew4 uj1Var = new uj1(vj1Var, null, (byte) 0);
                    kx8 kx8Var = new kx8(toe.b(l03Var, d03Var), l6e.a(i, g21Var, 4));
                    kx8Var.R(o03.b, kx8Var, uj1Var);
                    this.b = true;
                    Object a = ixe.a(iq4Var, kx8Var, true, this);
                    if (a != m03Var) {
                        a = fjcVar;
                    }
                    if (a == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                return fjcVar;
            default:
                jb3 jb3Var = (jb3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    q8f.b(obj);
                    l03 l03Var2 = (l03) this.c;
                    gs2 a2 = k9e.a();
                    m97 m97Var = new m97((ew4) obj2, a2, jb3Var.h.Q(), l03Var2.c());
                    wha whaVar = jb3Var.l;
                    Object d = ((i21) whaVar.d).d(m97Var);
                    if (d instanceof zk1) {
                        Throwable th = ((zk1) d).a;
                        if (th == null) {
                            throw new fm2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof al1)) {
                        if (((AtomicInteger) ((rjd) whaVar.e).a).getAndIncrement() == 0) {
                            i5e.b((l03) whaVar.b, new cn4(whaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == m03Var ? m03Var : h;
                    }
                    irb.b("Check failed.");
                } else {
                    if (z2) {
                        q8f.b(obj);
                        return obj;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

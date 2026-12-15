// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tj1 extends fqb implements jw4 {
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
                tj1 tj1Var2 = new tj1((jb3) obj3, (jw4) obj2, qz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((tj1) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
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
                qjc qjcVar = qjc.a;
                if (!z) {
                    e9f.b(obj);
                    l03 l03Var = (l03) this.c;
                    lq4 lq4Var = (lq4) obj3;
                    vj1 vj1Var = (vj1) obj2;
                    d03 d03Var = vj1Var.a;
                    int i = vj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = vj1Var.c;
                    jw4 uj1Var = new uj1(vj1Var, null, (byte) 0);
                    qx8 qx8Var = new qx8(hpe.b(l03Var, d03Var), z6e.a(i, g21Var, 4));
                    qx8Var.R(o03.b, qx8Var, uj1Var);
                    this.b = true;
                    Object a = wxe.a(lq4Var, qx8Var, true, this);
                    if (a != m03Var) {
                        a = qjcVar;
                    }
                    if (a == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e9f.b(obj);
                }
                return qjcVar;
            default:
                jb3 jb3Var = (jb3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    e9f.b(obj);
                    l03 l03Var2 = (l03) this.c;
                    gs2 a2 = y9e.a();
                    s97 s97Var = new s97((jw4) obj2, a2, jb3Var.h.Q(), l03Var2.c());
                    cia ciaVar = jb3Var.l;
                    Object d = ((i21) ciaVar.d).d(s97Var);
                    if (d instanceof zk1) {
                        Throwable th = ((zk1) d).a;
                        if (th == null) {
                            throw new fm2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof al1)) {
                        if (((AtomicInteger) ((ekd) ciaVar.e).a).getAndIncrement() == 0) {
                            w5e.b((l03) ciaVar.b, new fn4(ciaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == m03Var ? m03Var : h;
                    }
                    vrb.b("Check failed.");
                } else {
                    if (z2) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

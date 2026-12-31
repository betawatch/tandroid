// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fj1 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj1(Object obj, Object obj2, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                fj1 fj1Var = new fj1((uo4) obj3, (hj1) obj2, hx2Var, (byte) 0);
                fj1Var.c = obj;
                return fj1Var;
            default:
                fj1 fj1Var2 = new fj1((a93) obj3, (vu4) obj2, hx2Var, (byte) 1);
                fj1Var2.c = obj;
                return fj1Var2;
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((fj1) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        dy2 dy2Var = dy2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                fgf fgfVar = fgf.a;
                if (!z) {
                    x7i.b(obj);
                    cy2 cy2Var = (cy2) this.c;
                    uo4 uo4Var = (uo4) obj3;
                    hj1 hj1Var = (hj1) obj2;
                    ux2 ux2Var = hj1Var.a;
                    int i = hj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    f21 f21Var = hj1Var.c;
                    vu4 gj1Var = new gj1(hj1Var, null, (byte) 0);
                    vt8 vt8Var = new vt8(sqh.b(cy2Var, ux2Var), cdh.a(i, f21Var, 4));
                    vt8Var.R(fy2.b, vt8Var, gj1Var);
                    this.b = true;
                    Object a = jxh.a(uo4Var, vt8Var, true, this);
                    if (a != dy2Var) {
                        a = fgfVar;
                    }
                    if (a == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (!z) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                return fgfVar;
            default:
                a93 a93Var = (a93) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    x7i.b(obj);
                    cy2 cy2Var2 = (cy2) this.c;
                    cq2 a2 = eph.a();
                    u67 u67Var = new u67((vu4) obj2, a2, a93Var.h.j(), cy2Var2.c());
                    r7g r7gVar = a93Var.l;
                    Object d = ((h21) r7gVar.c).d(u67Var);
                    if (d instanceof kk1) {
                        Throwable th = ((kk1) d).a;
                        if (th == null) {
                            throw new ck2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof lk1)) {
                        if (((AtomicInteger) ((tq9) r7gVar.d).b).getAndIncrement() == 0) {
                            w4h.b((cy2) r7gVar.a, new nl4(r7gVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == dy2Var ? dy2Var : h;
                    }
                    une.b("Check failed.");
                } else {
                    if (z2) {
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

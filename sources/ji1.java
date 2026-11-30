// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ji1 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(Object obj, Object obj2, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ji1 ji1Var = new ji1((kn4) obj3, (li1) obj2, ix2Var, (byte) 0);
                ji1Var.c = obj;
                return ji1Var;
            default:
                ji1 ji1Var2 = new ji1((x83) obj3, (ft4) obj2, ix2Var, (byte) 1);
                ji1Var2.c = obj;
                return ji1Var2;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((ji1) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        ey2 ey2Var = ey2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                xbc xbcVar = xbc.a;
                if (!z) {
                    k0f.b(obj);
                    dy2 dy2Var = (dy2) this.c;
                    kn4 kn4Var = (kn4) obj3;
                    li1 li1Var = (li1) obj2;
                    vx2 vx2Var = li1Var.a;
                    int i = li1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    y01 y01Var = li1Var.c;
                    ft4 ki1Var = new ki1(li1Var, null, (byte) 0);
                    yq8 yq8Var = new yq8(d7e.b(dy2Var, vx2Var), jyd.a(i, y01Var, 4));
                    yq8Var.R(gy2.b, yq8Var, ki1Var);
                    this.b = true;
                    Object a = qoe.a(kn4Var, yq8Var, true, this);
                    if (a != ey2Var) {
                        a = xbcVar;
                    }
                    if (a == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (!z) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                return xbcVar;
            default:
                x83 x83Var = (x83) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    k0f.b(obj);
                    dy2 dy2Var2 = (dy2) this.c;
                    eq2 a2 = uzd.a();
                    o47 o47Var = new o47((ft4) obj2, a2, x83Var.h.r(), dy2Var2.c());
                    i1d i1dVar = x83Var.l;
                    Object d = ((a11) i1dVar.d).d(o47Var);
                    if (d instanceof pj1) {
                        Throwable th = ((pj1) d).a;
                        if (th == null) {
                            throw new dk2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof qj1)) {
                        if (((AtomicInteger) ((wbd) i1dVar.e).b).getAndIncrement() == 0) {
                            cxd.b((dy2) i1dVar.b, new ck4(i1dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == ey2Var ? ey2Var : h;
                    }
                    wtb.i("Check failed.");
                } else {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

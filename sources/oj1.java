// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oj1 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj1(Object obj, Object obj2, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                oj1 oj1Var = new oj1((rp4) obj3, (qj1) obj2, bz2Var, (byte) 0);
                oj1Var.c = obj;
                return oj1Var;
            default:
                oj1 oj1Var2 = new oj1((sa3) obj3, (ov4) obj2, bz2Var, (byte) 1);
                oj1Var2.c = obj;
                return oj1Var2;
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((oj1) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        xz2 xz2Var = xz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                chc chcVar = chc.a;
                if (!z) {
                    i6f.b(obj);
                    wz2 wz2Var = (wz2) this.c;
                    rp4 rp4Var = (rp4) obj3;
                    qj1 qj1Var = (qj1) obj2;
                    oz2 oz2Var = qj1Var.a;
                    int i = qj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    b21 b21Var = qj1Var.c;
                    ov4 pj1Var = new pj1(qj1Var, null, (byte) 0);
                    ov8 ov8Var = new ov8(jme.b(wz2Var, oz2Var), h4e.a(i, b21Var, 4));
                    ov8Var.R(zz2.b, ov8Var, pj1Var);
                    this.b = true;
                    Object a = bve.a(rp4Var, ov8Var, true, this);
                    if (a != xz2Var) {
                        a = chcVar;
                    }
                    if (a == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (!z) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                return chcVar;
            default:
                sa3 sa3Var = (sa3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    i6f.b(obj);
                    wz2 wz2Var2 = (wz2) this.c;
                    qr2 a2 = a7e.a();
                    z77 z77Var = new z77((ov4) obj2, a2, sa3Var.h.G(), wz2Var2.c());
                    z6d z6dVar = sa3Var.l;
                    Object d = ((d21) z6dVar.d).d(z77Var);
                    if (d instanceof uk1) {
                        Throwable th = ((uk1) d).a;
                        if (th == null) {
                            throw new pl2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof vk1)) {
                        if (((AtomicInteger) ((mhd) z6dVar.e).a).getAndIncrement() == 0) {
                            e3e.b((wz2) z6dVar.b, new km4(z6dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == xz2Var ? xz2Var : h;
                    }
                    fpb.c("Check failed.");
                } else {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ji1 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji1(Object obj, Object obj2, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ji1 ji1Var = new ji1((pn4) obj3, (li1) obj2, kx2Var, (byte) 0);
                ji1Var.c = obj;
                return ji1Var;
            default:
                ji1 ji1Var2 = new ji1((a93) obj3, (kt4) obj2, kx2Var, (byte) 1);
                ji1Var2.c = obj;
                return ji1Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((ji1) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        gy2 gy2Var = gy2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                edc edcVar = edc.a;
                if (!z) {
                    e2f.b(obj);
                    fy2 fy2Var = (fy2) this.c;
                    pn4 pn4Var = (pn4) obj3;
                    li1 li1Var = (li1) obj2;
                    xx2 xx2Var = li1Var.a;
                    int i = li1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    y01 y01Var = li1Var.c;
                    kt4 ki1Var = new ki1(li1Var, null, (byte) 0);
                    hs8 hs8Var = new hs8(iie.b(fy2Var, xx2Var), j0e.a(i, y01Var, 4));
                    hs8Var.R(iy2.b, hs8Var, ki1Var);
                    this.b = true;
                    Object a = qqe.a(pn4Var, hs8Var, true, this);
                    if (a != gy2Var) {
                        a = edcVar;
                    }
                    if (a == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (!z) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                return edcVar;
            default:
                a93 a93Var = (a93) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    e2f.b(obj);
                    fy2 fy2Var2 = (fy2) this.c;
                    fq2 a2 = x2e.a();
                    q57 q57Var = new q57((kt4) obj2, a2, a93Var.h.p(), fy2Var2.c());
                    a3d a3dVar = a93Var.l;
                    Object d = ((a11) a3dVar.d).d(q57Var);
                    if (d instanceof pj1) {
                        Throwable th = ((pj1) d).a;
                        if (th == null) {
                            throw new ek2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof qj1)) {
                        if (((AtomicInteger) ((pdd) a3dVar.e).b).getAndIncrement() == 0) {
                            czd.b((fy2) a3dVar.b, new ik4(a3dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == gy2Var ? gy2Var : h;
                    }
                    llb.g("Check failed.");
                } else {
                    if (z2) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

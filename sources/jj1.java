// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jj1 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj1(Object obj, Object obj2, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                jj1 jj1Var = new jj1((hp4) obj3, (lj1) obj2, xy2Var, (byte) 0);
                jj1Var.c = obj;
                return jj1Var;
            default:
                jj1 jj1Var2 = new jj1((oa3) obj3, (bv4) obj2, xy2Var, (byte) 1);
                jj1Var2.c = obj;
                return jj1Var2;
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((jj1) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        tz2 tz2Var = tz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                gfc gfcVar = gfc.a;
                if (!z) {
                    j4f.b(obj);
                    sz2 sz2Var = (sz2) this.c;
                    hp4 hp4Var = (hp4) obj3;
                    lj1 lj1Var = (lj1) obj2;
                    kz2 kz2Var = lj1Var.a;
                    int i = lj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    w11 w11Var = lj1Var.c;
                    bv4 kj1Var = new kj1(lj1Var, null, (byte) 0);
                    bu8 bu8Var = new bu8(oke.b(sz2Var, kz2Var), m2e.a(i, w11Var, 4));
                    bu8Var.R(vz2.b, bu8Var, kj1Var);
                    this.b = true;
                    Object a = gte.a(hp4Var, bu8Var, true, this);
                    if (a != tz2Var) {
                        a = gfcVar;
                    }
                    if (a == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfcVar;
            default:
                oa3 oa3Var = (oa3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    j4f.b(obj);
                    sz2 sz2Var2 = (sz2) this.c;
                    mr2 a2 = f5e.a();
                    j77 j77Var = new j77((bv4) obj2, a2, oa3Var.h.s(), sz2Var2.c());
                    d5d d5dVar = oa3Var.l;
                    Object d = ((y11) d5dVar.d).d(j77Var);
                    if (d instanceof pk1) {
                        Throwable th = ((pk1) d).a;
                        if (th == null) {
                            throw new ll2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof qk1)) {
                        if (((AtomicInteger) ((rfd) d5dVar.e).a).getAndIncrement() == 0) {
                            j1e.b((sz2) d5dVar.b, new zl4(d5dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == tz2Var ? tz2Var : h;
                    }
                    knb.g("Check failed.");
                } else {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

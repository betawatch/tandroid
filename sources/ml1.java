// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ml1 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml1(Object obj, Object obj2, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ml1 ml1Var = new ml1((jv4) obj3, (ol1) obj2, x13Var, (byte) 0);
                ml1Var.c = obj;
                return ml1Var;
            default:
                ml1 ml1Var2 = new ml1((td3) obj3, (q15) obj2, x13Var, (byte) 1);
                ml1Var2.c = obj;
                return ml1Var2;
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((ml1) create(s23Var, x13Var)).invokeSuspend(nucVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        t23 t23Var = t23.a;
        Object obj3 = this.d;
        x13 x13Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                nuc nucVar = nuc.a;
                if (!z) {
                    jmf.b(obj);
                    s23 s23Var = (s23) this.c;
                    jv4 jv4Var = (jv4) obj3;
                    ol1 ol1Var = (ol1) obj2;
                    k23 k23Var = ol1Var.a;
                    int i = ol1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    y31 y31Var = ol1Var.c;
                    q15 nl1Var = new nl1(ol1Var, x13Var, (byte) 0);
                    x59 x59Var = new x59(z2f.b(s23Var, k23Var), hke.a(i, y31Var, 4));
                    x59Var.R(v23.b, x59Var, nl1Var);
                    this.b = true;
                    Object a = hbf.a(jv4Var, x59Var, true, this);
                    if (a != t23Var) {
                        a = nucVar;
                    }
                    if (a == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (!z) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                return nucVar;
            default:
                td3 td3Var = (td3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    jmf.b(obj);
                    s23 s23Var2 = (s23) this.c;
                    ou2 a2 = q1f.a();
                    vg7 vg7Var = new vg7((q15) obj2, a2, td3Var.h.a0(), s23Var2.c());
                    omd omdVar = td3Var.l;
                    Object d = ((a41) omdVar.d).d(vg7Var);
                    if (d instanceof tm1) {
                        Throwable th = ((tm1) d).a;
                        if (th == null) {
                            throw new lo2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof um1)) {
                        if (((AtomicInteger) ((fxd) omdVar.e).b).getAndIncrement() == 0) {
                            bje.b((s23) omdVar.b, new ds4(omdVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == t23Var ? t23Var : h;
                    }
                    w5c.h("Check failed.");
                } else {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

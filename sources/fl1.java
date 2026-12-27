// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fl1 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl1(Object obj, Object obj2, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                fl1 fl1Var = new fl1((cv4) obj3, (hl1) obj2, o13Var, (byte) 0);
                fl1Var.c = obj;
                return fl1Var;
            default:
                fl1 fl1Var2 = new fl1((kd3) obj3, (j15) obj2, o13Var, (byte) 1);
                fl1Var2.c = obj;
                return fl1Var2;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((fl1) create(j23Var, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        k23 k23Var = k23.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                fce fceVar = fce.a;
                if (!z) {
                    c4h.b(obj);
                    j23 j23Var = (j23) this.c;
                    cv4 cv4Var = (cv4) obj3;
                    hl1 hl1Var = (hl1) obj2;
                    b23 b23Var = hl1Var.a;
                    int i = hl1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    r31 r31Var = hl1Var.c;
                    j15 gl1Var = new gl1(hl1Var, null, (byte) 0);
                    t49 t49Var = new t49(hlg.b(j23Var, b23Var), i2g.a(i, r31Var, 4));
                    t49Var.R(m23.b, t49Var, gl1Var);
                    this.b = true;
                    Object a = ctg.a(cv4Var, t49Var, true, this);
                    if (a != k23Var) {
                        a = fceVar;
                    }
                    if (a == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (!z) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                return fceVar;
            default:
                kd3 kd3Var = (kd3) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    c4h.b(obj);
                    j23 j23Var2 = (j23) this.c;
                    fu2 a2 = sjg.a();
                    yf7 yf7Var = new yf7((j15) obj2, a2, kd3Var.h.h(), j23Var2.c());
                    jqa jqaVar = kd3Var.l;
                    Object d = ((t31) jqaVar.d).d(yf7Var);
                    if (d instanceof mm1) {
                        Throwable th = ((mm1) d).a;
                        if (th == null) {
                            throw new co2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof nm1)) {
                        if (((AtomicInteger) ((xef) jqaVar.e).b).getAndIncrement() == 0) {
                            z0g.b((j23) jqaVar.b, new tr4(jqaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == k23Var ? k23Var : h;
                    }
                    ujd.b("Check failed.");
                } else {
                    if (z2) {
                        c4h.b(obj);
                        return obj;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}

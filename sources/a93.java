// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a93 extends yib implements ws4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ w93 n;
    public final /* synthetic */ nba r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a93(w93 w93Var, nba nbaVar, fy2 fy2Var) {
        super(1, fy2Var);
        this.n = w93Var;
        this.r = nbaVar;
    }

    @Override // qg0
    public final fy2 create(fy2 fy2Var) {
        return new a93(this.n, this.r, fy2Var);
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        return ((a93) create((fy2) obj)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        am7 cm7Var;
        eb9 eb9Var;
        hb9 hb9Var;
        hb9 hb9Var2;
        Iterator it;
        am7 am7Var;
        eb9 eb9Var2;
        hb9 hb9Var3;
        z83 z83Var;
        cm7 cm7Var2;
        hb9 hb9Var4;
        eb9 eb9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        nba nbaVar = this.r;
        w93 w93Var = this.n;
        bz2 bz2Var = bz2.a;
        if (b2 == 0) {
            w0f.b(obj);
            cm7Var = new cm7();
            eb9Var = new eb9();
            hb9Var = new hb9();
            this.a = cm7Var;
            this.b = eb9Var;
            this.c = hb9Var;
            this.d = hb9Var;
            this.h = (byte) 1;
            obj = w93Var.h(true, this);
            if (obj != bz2Var) {
                hb9Var2 = hb9Var;
            }
            return bz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    w0f.b(obj);
                    return new s73(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (am7) this.c;
                hb9Var4 = (hb9) this.b;
                eb9Var3 = (eb9) this.a;
                w0f.b(obj);
                obj2 = obj4;
                try {
                    eb9Var3.a = true;
                    ((cm7) obj2).f(null);
                    Object obj5 = hb9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    it5 c = w93Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != bz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new s73(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return bz2Var;
                } catch (Throwable th) {
                    ((cm7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            z83Var = (z83) this.d;
            hb9Var3 = (hb9) this.c;
            eb9Var2 = (eb9) this.b;
            am7Var = (am7) this.a;
            w0f.b(obj);
            while (it.hasNext()) {
                kt4 kt4Var = (kt4) it.next();
                this.a = am7Var;
                this.b = eb9Var2;
                this.c = hb9Var3;
                this.d = z83Var;
                this.e = it;
                this.h = (byte) 2;
                if (kt4Var.invoke(z83Var, this) == bz2Var) {
                    break;
                }
            }
            hb9Var2 = hb9Var3;
            eb9Var = eb9Var2;
            cm7Var = am7Var;
            nbaVar.c = null;
            this.a = eb9Var;
            this.b = hb9Var2;
            this.c = cm7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            cm7Var2 = (cm7) cm7Var;
            if (cm7Var2.d(this) != bz2Var) {
                hb9Var4 = hb9Var2;
                eb9Var3 = eb9Var;
                obj2 = cm7Var2;
                eb9Var3.a = true;
                ((cm7) obj2).f(null);
                Object obj52 = hb9Var4.a;
                if (obj52 == null) {
                }
                it5 c2 = w93Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != bz2Var) {
                }
            }
            return bz2Var;
        }
        hb9Var = (hb9) this.d;
        hb9Var2 = (hb9) this.c;
        eb9Var = (eb9) this.b;
        cm7Var = (am7) this.a;
        w0f.b(obj);
        hb9Var.a = ((s73) obj).b;
        z83 z83Var2 = new z83(cm7Var, eb9Var, hb9Var2, w93Var);
        List list = (List) nbaVar.c;
        if (list != null) {
            it = list.iterator();
            am7Var = cm7Var;
            eb9Var2 = eb9Var;
            hb9Var3 = hb9Var2;
            z83Var = z83Var2;
            while (it.hasNext()) {
            }
            hb9Var2 = hb9Var3;
            eb9Var = eb9Var2;
            cm7Var = am7Var;
        }
        nbaVar.c = null;
        this.a = eb9Var;
        this.b = hb9Var2;
        this.c = cm7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        cm7Var2 = (cm7) cm7Var;
        if (cm7Var2.d(this) != bz2Var) {
        }
        return bz2Var;
    }
}

// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oc3 extends uyb implements v05 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ kd3 n;
    public final /* synthetic */ jqa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(kd3 kd3Var, jqa jqaVar, o13 o13Var) {
        super(1, o13Var);
        this.n = kd3Var;
        this.r = jqaVar;
    }

    @Override // hi0
    public final o13 create(o13 o13Var) {
        return new oc3(this.n, this.r, o13Var);
    }

    @Override // v05
    public final Object invoke(Object obj) {
        return ((oc3) create((o13) obj)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cx7 ex7Var;
        xo9 xo9Var;
        ap9 ap9Var;
        ap9 ap9Var2;
        Iterator it;
        cx7 cx7Var;
        xo9 xo9Var2;
        ap9 ap9Var3;
        nc3 nc3Var;
        ex7 ex7Var2;
        ap9 ap9Var4;
        xo9 xo9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        jqa jqaVar = this.r;
        kd3 kd3Var = this.n;
        k23 k23Var = k23.a;
        if (b2 == 0) {
            c4h.b(obj);
            ex7Var = new ex7();
            xo9Var = new xo9();
            ap9Var = new ap9();
            this.a = ex7Var;
            this.b = xo9Var;
            this.c = ap9Var;
            this.d = ap9Var;
            this.h = (byte) 1;
            obj = kd3Var.h(true, this);
            if (obj != k23Var) {
                ap9Var2 = ap9Var;
            }
            return k23Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    c4h.b(obj);
                    return new gb3(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (cx7) this.c;
                ap9Var4 = (ap9) this.b;
                xo9Var3 = (xo9) this.a;
                c4h.b(obj);
                obj2 = obj4;
                try {
                    xo9Var3.a = true;
                    ((ex7) obj2).f(null);
                    Object obj5 = ap9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    z36 c = kd3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != k23Var) {
                        obj = b;
                        obj3 = obj5;
                        return new gb3(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return k23Var;
                } catch (Throwable th) {
                    ((ex7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            nc3Var = (nc3) this.d;
            ap9Var3 = (ap9) this.c;
            xo9Var2 = (xo9) this.b;
            cx7Var = (cx7) this.a;
            c4h.b(obj);
            while (it.hasNext()) {
                j15 j15Var = (j15) it.next();
                this.a = cx7Var;
                this.b = xo9Var2;
                this.c = ap9Var3;
                this.d = nc3Var;
                this.e = it;
                this.h = (byte) 2;
                if (j15Var.invoke(nc3Var, this) == k23Var) {
                    break;
                }
            }
            ap9Var2 = ap9Var3;
            xo9Var = xo9Var2;
            ex7Var = cx7Var;
            jqaVar.d = null;
            this.a = xo9Var;
            this.b = ap9Var2;
            this.c = ex7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            ex7Var2 = (ex7) ex7Var;
            if (ex7Var2.d(this) != k23Var) {
                ap9Var4 = ap9Var2;
                xo9Var3 = xo9Var;
                obj2 = ex7Var2;
                xo9Var3.a = true;
                ((ex7) obj2).f(null);
                Object obj52 = ap9Var4.a;
                if (obj52 == null) {
                }
                z36 c2 = kd3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != k23Var) {
                }
            }
            return k23Var;
        }
        ap9Var = (ap9) this.d;
        ap9Var2 = (ap9) this.c;
        xo9Var = (xo9) this.b;
        ex7Var = (cx7) this.a;
        c4h.b(obj);
        ap9Var.a = ((gb3) obj).b;
        nc3 nc3Var2 = new nc3(ex7Var, xo9Var, ap9Var2, kd3Var);
        List list = (List) jqaVar.d;
        if (list != null) {
            it = list.iterator();
            cx7Var = ex7Var;
            xo9Var2 = xo9Var;
            ap9Var3 = ap9Var2;
            nc3Var = nc3Var2;
            while (it.hasNext()) {
            }
            ap9Var2 = ap9Var3;
            xo9Var = xo9Var2;
            ex7Var = cx7Var;
        }
        jqaVar.d = null;
        this.a = xo9Var;
        this.b = ap9Var2;
        this.c = ex7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        ex7Var2 = (ex7) ex7Var;
        if (ex7Var2.d(this) != k23Var) {
        }
        return k23Var;
    }
}

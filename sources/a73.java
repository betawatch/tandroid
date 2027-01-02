// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a73 extends sdb implements ns4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ w73 n;
    public final /* synthetic */ f8a r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a73(w73 w73Var, f8a f8aVar, iw2 iw2Var) {
        super(1, iw2Var);
        this.n = w73Var;
        this.r = f8aVar;
    }

    @Override // hh0
    public final iw2 create(iw2 iw2Var) {
        return new a73(this.n, this.r, iw2Var);
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        return ((a73) create((iw2) obj)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xk7 zk7Var;
        g99 g99Var;
        j99 j99Var;
        j99 j99Var2;
        Iterator it;
        xk7 xk7Var;
        g99 g99Var2;
        j99 j99Var3;
        z63 z63Var;
        zk7 zk7Var2;
        j99 j99Var4;
        g99 g99Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        f8a f8aVar = this.r;
        w73 w73Var = this.n;
        dx2 dx2Var = dx2.a;
        if (b2 == 0) {
            d8i.b(obj);
            zk7Var = new zk7();
            g99Var = new g99();
            j99Var = new j99();
            this.a = zk7Var;
            this.b = g99Var;
            this.c = j99Var;
            this.d = j99Var;
            this.h = (byte) 1;
            obj = w73Var.h(true, this);
            if (obj != dx2Var) {
                j99Var2 = j99Var;
            }
            return dx2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    d8i.b(obj);
                    return new s53(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (xk7) this.c;
                j99Var4 = (j99) this.b;
                g99Var3 = (g99) this.a;
                d8i.b(obj);
                obj2 = obj4;
                try {
                    g99Var3.a = true;
                    ((zk7) obj2).f(null);
                    Object obj5 = j99Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ft5 c = w73Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != dx2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new s53(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return dx2Var;
                } catch (Throwable th) {
                    ((zk7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            z63Var = (z63) this.d;
            j99Var3 = (j99) this.c;
            g99Var2 = (g99) this.b;
            xk7Var = (xk7) this.a;
            d8i.b(obj);
            while (it.hasNext()) {
                bt4 bt4Var = (bt4) it.next();
                this.a = xk7Var;
                this.b = g99Var2;
                this.c = j99Var3;
                this.d = z63Var;
                this.e = it;
                this.h = (byte) 2;
                if (bt4Var.invoke(z63Var, this) == dx2Var) {
                    break;
                }
            }
            j99Var2 = j99Var3;
            g99Var = g99Var2;
            zk7Var = xk7Var;
            f8aVar.c = null;
            this.a = g99Var;
            this.b = j99Var2;
            this.c = zk7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            zk7Var2 = (zk7) zk7Var;
            if (zk7Var2.d(this) != dx2Var) {
                j99Var4 = j99Var2;
                g99Var3 = g99Var;
                obj2 = zk7Var2;
                g99Var3.a = true;
                ((zk7) obj2).f(null);
                Object obj52 = j99Var4.a;
                if (obj52 == null) {
                }
                ft5 c2 = w73Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != dx2Var) {
                }
            }
            return dx2Var;
        }
        j99Var = (j99) this.d;
        j99Var2 = (j99) this.c;
        g99Var = (g99) this.b;
        zk7Var = (xk7) this.a;
        d8i.b(obj);
        j99Var.a = ((s53) obj).b;
        z63 z63Var2 = new z63(zk7Var, g99Var, j99Var2, w73Var);
        List list = (List) f8aVar.c;
        if (list != null) {
            it = list.iterator();
            xk7Var = zk7Var;
            g99Var2 = g99Var;
            j99Var3 = j99Var2;
            z63Var = z63Var2;
            while (it.hasNext()) {
            }
            j99Var2 = j99Var3;
            g99Var = g99Var2;
            zk7Var = xk7Var;
        }
        f8aVar.c = null;
        this.a = g99Var;
        this.b = j99Var2;
        this.c = zk7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        zk7Var2 = (zk7) zk7Var;
        if (zk7Var2.d(this) != dx2Var) {
        }
        return dx2Var;
    }
}

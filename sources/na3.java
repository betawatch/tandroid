// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class na3 extends spb implements qv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ jb3 n;
    public final /* synthetic */ wha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(jb3 jb3Var, wha whaVar, qz2 qz2Var) {
        super(1, qz2Var);
        this.n = jb3Var;
        this.r = whaVar;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new na3(this.n, this.r, qz2Var);
    }

    @Override // qv4
    public final Object invoke(Object obj) {
        return ((na3) create((qz2) obj)).invokeSuspend(fjc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        eq7 gq7Var;
        ih9 ih9Var;
        lh9 lh9Var;
        lh9 lh9Var2;
        Iterator it;
        eq7 eq7Var;
        ih9 ih9Var2;
        lh9 lh9Var3;
        ma3 ma3Var;
        gq7 gq7Var2;
        lh9 lh9Var4;
        ih9 ih9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        wha whaVar = this.r;
        jb3 jb3Var = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            q8f.b(obj);
            gq7Var = new gq7();
            ih9Var = new ih9();
            lh9Var = new lh9();
            this.a = gq7Var;
            this.b = ih9Var;
            this.c = lh9Var;
            this.d = lh9Var;
            this.h = (byte) 1;
            obj = jb3Var.h(true, this);
            if (obj != m03Var) {
                lh9Var2 = lh9Var;
            }
            return m03Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    q8f.b(obj);
                    return new f93(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (eq7) this.c;
                lh9Var4 = (lh9) this.b;
                ih9Var3 = (ih9) this.a;
                q8f.b(obj);
                obj2 = obj4;
                try {
                    ih9Var3.a = true;
                    ((gq7) obj2).f(null);
                    Object obj5 = lh9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ux5 c = jb3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != m03Var) {
                        obj = b;
                        obj3 = obj5;
                        return new f93(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return m03Var;
                } catch (Throwable th) {
                    ((gq7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            ma3Var = (ma3) this.d;
            lh9Var3 = (lh9) this.c;
            ih9Var2 = (ih9) this.b;
            eq7Var = (eq7) this.a;
            q8f.b(obj);
            while (it.hasNext()) {
                ew4 ew4Var = (ew4) it.next();
                this.a = eq7Var;
                this.b = ih9Var2;
                this.c = lh9Var3;
                this.d = ma3Var;
                this.e = it;
                this.h = (byte) 2;
                if (ew4Var.invoke(ma3Var, this) == m03Var) {
                    break;
                }
            }
            lh9Var2 = lh9Var3;
            ih9Var = ih9Var2;
            gq7Var = eq7Var;
            whaVar.d = null;
            this.a = ih9Var;
            this.b = lh9Var2;
            this.c = gq7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            gq7Var2 = (gq7) gq7Var;
            if (gq7Var2.d(this) != m03Var) {
                lh9Var4 = lh9Var2;
                ih9Var3 = ih9Var;
                obj2 = gq7Var2;
                ih9Var3.a = true;
                ((gq7) obj2).f(null);
                Object obj52 = lh9Var4.a;
                if (obj52 == null) {
                }
                ux5 c2 = jb3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != m03Var) {
                }
            }
            return m03Var;
        }
        lh9Var = (lh9) this.d;
        lh9Var2 = (lh9) this.c;
        ih9Var = (ih9) this.b;
        gq7Var = (eq7) this.a;
        q8f.b(obj);
        lh9Var.a = ((f93) obj).b;
        ma3 ma3Var2 = new ma3(gq7Var, ih9Var, lh9Var2, jb3Var);
        List list = (List) whaVar.d;
        if (list != null) {
            it = list.iterator();
            eq7Var = gq7Var;
            ih9Var2 = ih9Var;
            lh9Var3 = lh9Var2;
            ma3Var = ma3Var2;
            while (it.hasNext()) {
            }
            lh9Var2 = lh9Var3;
            ih9Var = ih9Var2;
            gq7Var = eq7Var;
        }
        whaVar.d = null;
        this.a = ih9Var;
        this.b = lh9Var2;
        this.c = gq7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        gq7Var2 = (gq7) gq7Var;
        if (gq7Var2.d(this) != m03Var) {
        }
        return m03Var;
    }
}

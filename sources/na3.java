// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class na3 extends zpb implements sv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ jb3 n;
    public final /* synthetic */ zha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(jb3 jb3Var, zha zhaVar, qz2 qz2Var) {
        super(1, qz2Var);
        this.n = jb3Var;
        this.r = zhaVar;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new na3(this.n, this.r, qz2Var);
    }

    @Override // sv4
    public final Object invoke(Object obj) {
        return ((na3) create((qz2) obj)).invokeSuspend(mjc.a);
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
        hq7 jq7Var;
        lh9 lh9Var;
        oh9 oh9Var;
        oh9 oh9Var2;
        Iterator it;
        hq7 hq7Var;
        lh9 lh9Var2;
        oh9 oh9Var3;
        ma3 ma3Var;
        jq7 jq7Var2;
        oh9 oh9Var4;
        lh9 lh9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        zha zhaVar = this.r;
        jb3 jb3Var = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            a9f.b(obj);
            jq7Var = new jq7();
            lh9Var = new lh9();
            oh9Var = new oh9();
            this.a = jq7Var;
            this.b = lh9Var;
            this.c = oh9Var;
            this.d = oh9Var;
            this.h = (byte) 1;
            obj = jb3Var.h(true, this);
            if (obj != m03Var) {
                oh9Var2 = oh9Var;
            }
            return m03Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    a9f.b(obj);
                    return new f93(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (hq7) this.c;
                oh9Var4 = (oh9) this.b;
                lh9Var3 = (lh9) this.a;
                a9f.b(obj);
                obj2 = obj4;
                try {
                    lh9Var3.a = true;
                    ((jq7) obj2).f(null);
                    Object obj5 = oh9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    wx5 c = jb3Var.c();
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
                    ((jq7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            ma3Var = (ma3) this.d;
            oh9Var3 = (oh9) this.c;
            lh9Var2 = (lh9) this.b;
            hq7Var = (hq7) this.a;
            a9f.b(obj);
            while (it.hasNext()) {
                gw4 gw4Var = (gw4) it.next();
                this.a = hq7Var;
                this.b = lh9Var2;
                this.c = oh9Var3;
                this.d = ma3Var;
                this.e = it;
                this.h = (byte) 2;
                if (gw4Var.invoke(ma3Var, this) == m03Var) {
                    break;
                }
            }
            oh9Var2 = oh9Var3;
            lh9Var = lh9Var2;
            jq7Var = hq7Var;
            zhaVar.d = null;
            this.a = lh9Var;
            this.b = oh9Var2;
            this.c = jq7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            jq7Var2 = (jq7) jq7Var;
            if (jq7Var2.d(this) != m03Var) {
                oh9Var4 = oh9Var2;
                lh9Var3 = lh9Var;
                obj2 = jq7Var2;
                lh9Var3.a = true;
                ((jq7) obj2).f(null);
                Object obj52 = oh9Var4.a;
                if (obj52 == null) {
                }
                wx5 c2 = jb3Var.c();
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
        oh9Var = (oh9) this.d;
        oh9Var2 = (oh9) this.c;
        lh9Var = (lh9) this.b;
        jq7Var = (hq7) this.a;
        a9f.b(obj);
        oh9Var.a = ((f93) obj).b;
        ma3 ma3Var2 = new ma3(jq7Var, lh9Var, oh9Var2, jb3Var);
        List list = (List) zhaVar.d;
        if (list != null) {
            it = list.iterator();
            hq7Var = jq7Var;
            lh9Var2 = lh9Var;
            oh9Var3 = oh9Var2;
            ma3Var = ma3Var2;
            while (it.hasNext()) {
            }
            oh9Var2 = oh9Var3;
            lh9Var = lh9Var2;
            jq7Var = hq7Var;
        }
        zhaVar.d = null;
        this.a = lh9Var;
        this.b = oh9Var2;
        this.c = jq7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        jq7Var2 = (jq7) jq7Var;
        if (jq7Var2.d(this) != m03Var) {
        }
        return m03Var;
    }
}

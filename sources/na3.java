// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class na3 extends fqb implements vv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ jb3 n;
    public final /* synthetic */ cia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(jb3 jb3Var, cia ciaVar, qz2 qz2Var) {
        super(1, qz2Var);
        this.n = jb3Var;
        this.r = ciaVar;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new na3(this.n, this.r, qz2Var);
    }

    @Override // vv4
    public final Object invoke(Object obj) {
        return ((na3) create((qz2) obj)).invokeSuspend(qjc.a);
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
        kq7 mq7Var;
        oh9 oh9Var;
        rh9 rh9Var;
        rh9 rh9Var2;
        Iterator it;
        kq7 kq7Var;
        oh9 oh9Var2;
        rh9 rh9Var3;
        ma3 ma3Var;
        mq7 mq7Var2;
        rh9 rh9Var4;
        oh9 oh9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        cia ciaVar = this.r;
        jb3 jb3Var = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            e9f.b(obj);
            mq7Var = new mq7();
            oh9Var = new oh9();
            rh9Var = new rh9();
            this.a = mq7Var;
            this.b = oh9Var;
            this.c = rh9Var;
            this.d = rh9Var;
            this.h = (byte) 1;
            obj = jb3Var.h(true, this);
            if (obj != m03Var) {
                rh9Var2 = rh9Var;
            }
            return m03Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    e9f.b(obj);
                    return new f93(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (kq7) this.c;
                rh9Var4 = (rh9) this.b;
                oh9Var3 = (oh9) this.a;
                e9f.b(obj);
                obj2 = obj4;
                try {
                    oh9Var3.a = true;
                    ((mq7) obj2).f(null);
                    Object obj5 = rh9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    zx5 c = jb3Var.c();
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
                    ((mq7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            ma3Var = (ma3) this.d;
            rh9Var3 = (rh9) this.c;
            oh9Var2 = (oh9) this.b;
            kq7Var = (kq7) this.a;
            e9f.b(obj);
            while (it.hasNext()) {
                jw4 jw4Var = (jw4) it.next();
                this.a = kq7Var;
                this.b = oh9Var2;
                this.c = rh9Var3;
                this.d = ma3Var;
                this.e = it;
                this.h = (byte) 2;
                if (jw4Var.invoke(ma3Var, this) == m03Var) {
                    break;
                }
            }
            rh9Var2 = rh9Var3;
            oh9Var = oh9Var2;
            mq7Var = kq7Var;
            ciaVar.d = null;
            this.a = oh9Var;
            this.b = rh9Var2;
            this.c = mq7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            mq7Var2 = (mq7) mq7Var;
            if (mq7Var2.d(this) != m03Var) {
                rh9Var4 = rh9Var2;
                oh9Var3 = oh9Var;
                obj2 = mq7Var2;
                oh9Var3.a = true;
                ((mq7) obj2).f(null);
                Object obj52 = rh9Var4.a;
                if (obj52 == null) {
                }
                zx5 c2 = jb3Var.c();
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
        rh9Var = (rh9) this.d;
        rh9Var2 = (rh9) this.c;
        oh9Var = (oh9) this.b;
        mq7Var = (kq7) this.a;
        e9f.b(obj);
        rh9Var.a = ((f93) obj).b;
        ma3 ma3Var2 = new ma3(mq7Var, oh9Var, rh9Var2, jb3Var);
        List list = (List) ciaVar.d;
        if (list != null) {
            it = list.iterator();
            kq7Var = mq7Var;
            oh9Var2 = oh9Var;
            rh9Var3 = rh9Var2;
            ma3Var = ma3Var2;
            while (it.hasNext()) {
            }
            rh9Var2 = rh9Var3;
            oh9Var = oh9Var2;
            mq7Var = kq7Var;
        }
        ciaVar.d = null;
        this.a = oh9Var;
        this.b = rh9Var2;
        this.c = mq7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        mq7Var2 = (mq7) mq7Var;
        if (mq7Var2.d(this) != m03Var) {
        }
        return m03Var;
    }
}

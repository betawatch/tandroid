// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class na3 extends dqb implements tv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ jb3 n;
    public final /* synthetic */ aia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(jb3 jb3Var, aia aiaVar, qz2 qz2Var) {
        super(1, qz2Var);
        this.n = jb3Var;
        this.r = aiaVar;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new na3(this.n, this.r, qz2Var);
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        return ((na3) create((qz2) obj)).invokeSuspend(ojc.a);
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
        iq7 kq7Var;
        mh9 mh9Var;
        ph9 ph9Var;
        ph9 ph9Var2;
        Iterator it;
        iq7 iq7Var;
        mh9 mh9Var2;
        ph9 ph9Var3;
        ma3 ma3Var;
        kq7 kq7Var2;
        ph9 ph9Var4;
        mh9 mh9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        aia aiaVar = this.r;
        jb3 jb3Var = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            c9f.b(obj);
            kq7Var = new kq7();
            mh9Var = new mh9();
            ph9Var = new ph9();
            this.a = kq7Var;
            this.b = mh9Var;
            this.c = ph9Var;
            this.d = ph9Var;
            this.h = (byte) 1;
            obj = jb3Var.h(true, this);
            if (obj != m03Var) {
                ph9Var2 = ph9Var;
            }
            return m03Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    c9f.b(obj);
                    return new f93(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (iq7) this.c;
                ph9Var4 = (ph9) this.b;
                mh9Var3 = (mh9) this.a;
                c9f.b(obj);
                obj2 = obj4;
                try {
                    mh9Var3.a = true;
                    ((kq7) obj2).f(null);
                    Object obj5 = ph9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    xx5 c = jb3Var.c();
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
                    ((kq7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            ma3Var = (ma3) this.d;
            ph9Var3 = (ph9) this.c;
            mh9Var2 = (mh9) this.b;
            iq7Var = (iq7) this.a;
            c9f.b(obj);
            while (it.hasNext()) {
                hw4 hw4Var = (hw4) it.next();
                this.a = iq7Var;
                this.b = mh9Var2;
                this.c = ph9Var3;
                this.d = ma3Var;
                this.e = it;
                this.h = (byte) 2;
                if (hw4Var.invoke(ma3Var, this) == m03Var) {
                    break;
                }
            }
            ph9Var2 = ph9Var3;
            mh9Var = mh9Var2;
            kq7Var = iq7Var;
            aiaVar.d = null;
            this.a = mh9Var;
            this.b = ph9Var2;
            this.c = kq7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            kq7Var2 = (kq7) kq7Var;
            if (kq7Var2.d(this) != m03Var) {
                ph9Var4 = ph9Var2;
                mh9Var3 = mh9Var;
                obj2 = kq7Var2;
                mh9Var3.a = true;
                ((kq7) obj2).f(null);
                Object obj52 = ph9Var4.a;
                if (obj52 == null) {
                }
                xx5 c2 = jb3Var.c();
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
        ph9Var = (ph9) this.d;
        ph9Var2 = (ph9) this.c;
        mh9Var = (mh9) this.b;
        kq7Var = (iq7) this.a;
        c9f.b(obj);
        ph9Var.a = ((f93) obj).b;
        ma3 ma3Var2 = new ma3(kq7Var, mh9Var, ph9Var2, jb3Var);
        List list = (List) aiaVar.d;
        if (list != null) {
            it = list.iterator();
            iq7Var = kq7Var;
            mh9Var2 = mh9Var;
            ph9Var3 = ph9Var2;
            ma3Var = ma3Var2;
            while (it.hasNext()) {
            }
            ph9Var2 = ph9Var3;
            mh9Var = mh9Var2;
            kq7Var = iq7Var;
        }
        aiaVar.d = null;
        this.a = mh9Var;
        this.b = ph9Var2;
        this.c = kq7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        kq7Var2 = (kq7) kq7Var;
        if (kq7Var2.d(this) != m03Var) {
        }
        return m03Var;
    }
}

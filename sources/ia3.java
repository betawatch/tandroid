// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ia3 extends lsb implements aw4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ eb3 n;
    public final /* synthetic */ yja r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia3(eb3 eb3Var, yja yjaVar, nz2 nz2Var) {
        super(1, nz2Var);
        this.n = eb3Var;
        this.r = yjaVar;
    }

    @Override // yg0
    public final nz2 create(nz2 nz2Var) {
        return new ia3(this.n, this.r, nz2Var);
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        return ((ia3) create((nz2) obj)).invokeSuspend(emc.a);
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
        mr7 or7Var;
        jj9 jj9Var;
        mj9 mj9Var;
        mj9 mj9Var2;
        Iterator it;
        mr7 mr7Var;
        jj9 jj9Var2;
        mj9 mj9Var3;
        ha3 ha3Var;
        or7 or7Var2;
        mj9 mj9Var4;
        jj9 jj9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        yja yjaVar = this.r;
        eb3 eb3Var = this.n;
        j03 j03Var = j03.a;
        if (b2 == 0) {
            icf.b(obj);
            or7Var = new or7();
            jj9Var = new jj9();
            mj9Var = new mj9();
            this.a = or7Var;
            this.b = jj9Var;
            this.c = mj9Var;
            this.d = mj9Var;
            this.h = (byte) 1;
            obj = eb3Var.h(true, this);
            if (obj != j03Var) {
                mj9Var2 = mj9Var;
            }
            return j03Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    icf.b(obj);
                    return new a93(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (mr7) this.c;
                mj9Var4 = (mj9) this.b;
                jj9Var3 = (jj9) this.a;
                icf.b(obj);
                obj2 = obj4;
                try {
                    jj9Var3.a = true;
                    ((or7) obj2).f(null);
                    Object obj5 = mj9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ky5 c = eb3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != j03Var) {
                        obj = b;
                        obj3 = obj5;
                        return new a93(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return j03Var;
                } catch (Throwable th) {
                    ((or7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            ha3Var = (ha3) this.d;
            mj9Var3 = (mj9) this.c;
            jj9Var2 = (jj9) this.b;
            mr7Var = (mr7) this.a;
            icf.b(obj);
            while (it.hasNext()) {
                ow4 ow4Var = (ow4) it.next();
                this.a = mr7Var;
                this.b = jj9Var2;
                this.c = mj9Var3;
                this.d = ha3Var;
                this.e = it;
                this.h = (byte) 2;
                if (ow4Var.invoke(ha3Var, this) == j03Var) {
                    break;
                }
            }
            mj9Var2 = mj9Var3;
            jj9Var = jj9Var2;
            or7Var = mr7Var;
            yjaVar.d = null;
            this.a = jj9Var;
            this.b = mj9Var2;
            this.c = or7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            or7Var2 = (or7) or7Var;
            if (or7Var2.d(this) != j03Var) {
                mj9Var4 = mj9Var2;
                jj9Var3 = jj9Var;
                obj2 = or7Var2;
                jj9Var3.a = true;
                ((or7) obj2).f(null);
                Object obj52 = mj9Var4.a;
                if (obj52 == null) {
                }
                ky5 c2 = eb3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != j03Var) {
                }
            }
            return j03Var;
        }
        mj9Var = (mj9) this.d;
        mj9Var2 = (mj9) this.c;
        jj9Var = (jj9) this.b;
        or7Var = (mr7) this.a;
        icf.b(obj);
        mj9Var.a = ((a93) obj).b;
        ha3 ha3Var2 = new ha3(or7Var, jj9Var, mj9Var2, eb3Var);
        List list = (List) yjaVar.d;
        if (list != null) {
            it = list.iterator();
            mr7Var = or7Var;
            jj9Var2 = jj9Var;
            mj9Var3 = mj9Var2;
            ha3Var = ha3Var2;
            while (it.hasNext()) {
            }
            mj9Var2 = mj9Var3;
            jj9Var = jj9Var2;
            or7Var = mr7Var;
        }
        yjaVar.d = null;
        this.a = jj9Var;
        this.b = mj9Var2;
        this.c = or7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        or7Var2 = (or7) or7Var;
        if (or7Var2.d(this) != j03Var) {
        }
        return j03Var;
    }
}

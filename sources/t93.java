// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t93 extends lqb implements xw4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ pa3 n;
    public final /* synthetic */ zzf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t93(pa3 pa3Var, zzf zzfVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.n = pa3Var;
        this.r = zzfVar;
    }

    @Override // oh0
    public final wy2 create(wy2 wy2Var) {
        return new t93(this.n, this.r, wy2Var);
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        return ((t93) create((wy2) obj)).invokeSuspend(a8f.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr7 tr7Var;
        ji9 ji9Var;
        mi9 mi9Var;
        mi9 mi9Var2;
        Iterator it;
        rr7 rr7Var;
        ji9 ji9Var2;
        mi9 mi9Var3;
        s93 s93Var;
        tr7 tr7Var2;
        mi9 mi9Var4;
        ji9 ji9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        zzf zzfVar = this.r;
        pa3 pa3Var = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            wzh.b(obj);
            tr7Var = new tr7();
            ji9Var = new ji9();
            mi9Var = new mi9();
            this.a = tr7Var;
            this.b = ji9Var;
            this.c = mi9Var;
            this.d = mi9Var;
            this.h = (byte) 1;
            obj = pa3Var.h(true, this);
            if (obj != sz2Var) {
                mi9Var2 = mi9Var;
            }
            return sz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    wzh.b(obj);
                    return new l83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (rr7) this.c;
                mi9Var4 = (mi9) this.b;
                ji9Var3 = (ji9) this.a;
                wzh.b(obj);
                obj2 = obj4;
                try {
                    ji9Var3.a = true;
                    ((tr7) obj2).f(null);
                    Object obj5 = mi9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    oy5 c = pa3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != sz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new l83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return sz2Var;
                } catch (Throwable th) {
                    ((tr7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            s93Var = (s93) this.d;
            mi9Var3 = (mi9) this.c;
            ji9Var2 = (ji9) this.b;
            rr7Var = (rr7) this.a;
            wzh.b(obj);
            while (it.hasNext()) {
                lx4 lx4Var = (lx4) it.next();
                this.a = rr7Var;
                this.b = ji9Var2;
                this.c = mi9Var3;
                this.d = s93Var;
                this.e = it;
                this.h = (byte) 2;
                if (lx4Var.invoke(s93Var, this) == sz2Var) {
                    break;
                }
            }
            mi9Var2 = mi9Var3;
            ji9Var = ji9Var2;
            tr7Var = rr7Var;
            zzfVar.d = null;
            this.a = ji9Var;
            this.b = mi9Var2;
            this.c = tr7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            tr7Var2 = (tr7) tr7Var;
            if (tr7Var2.d(this) != sz2Var) {
                mi9Var4 = mi9Var2;
                ji9Var3 = ji9Var;
                obj2 = tr7Var2;
                ji9Var3.a = true;
                ((tr7) obj2).f(null);
                Object obj52 = mi9Var4.a;
                if (obj52 == null) {
                }
                oy5 c2 = pa3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != sz2Var) {
                }
            }
            return sz2Var;
        }
        mi9Var = (mi9) this.d;
        mi9Var2 = (mi9) this.c;
        ji9Var = (ji9) this.b;
        tr7Var = (rr7) this.a;
        wzh.b(obj);
        mi9Var.a = ((l83) obj).b;
        s93 s93Var2 = new s93(tr7Var, ji9Var, mi9Var2, pa3Var);
        List list = (List) zzfVar.d;
        if (list != null) {
            it = list.iterator();
            rr7Var = tr7Var;
            ji9Var2 = ji9Var;
            mi9Var3 = mi9Var2;
            s93Var = s93Var2;
            while (it.hasNext()) {
            }
            mi9Var2 = mi9Var3;
            ji9Var = ji9Var2;
            tr7Var = rr7Var;
        }
        zzfVar.d = null;
        this.a = ji9Var;
        this.b = mi9Var2;
        this.c = tr7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        tr7Var2 = (tr7) tr7Var;
        if (tr7Var2.d(this) != sz2Var) {
        }
        return sz2Var;
    }
}

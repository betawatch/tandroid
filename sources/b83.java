// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class b83 extends oib implements rs4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ x83 n;
    public final /* synthetic */ hba r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b83(x83 x83Var, hba hbaVar, ix2 ix2Var) {
        super(1, ix2Var);
        this.n = x83Var;
        this.r = hbaVar;
    }

    @Override // qf0
    public final ix2 create(ix2 ix2Var) {
        return new b83(this.n, this.r, ix2Var);
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        return ((b83) create((ix2) obj)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        fl7 hl7Var;
        ua9 ua9Var;
        xa9 xa9Var;
        xa9 xa9Var2;
        Iterator it;
        fl7 fl7Var;
        ua9 ua9Var2;
        xa9 xa9Var3;
        a83 a83Var;
        hl7 hl7Var2;
        xa9 xa9Var4;
        ua9 ua9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        hba hbaVar = this.r;
        x83 x83Var = this.n;
        ey2 ey2Var = ey2.a;
        if (b2 == 0) {
            k0f.b(obj);
            hl7Var = new hl7();
            ua9Var = new ua9();
            xa9Var = new xa9();
            this.a = hl7Var;
            this.b = ua9Var;
            this.c = xa9Var;
            this.d = xa9Var;
            this.h = (byte) 1;
            obj = x83Var.h(true, this);
            if (obj != ey2Var) {
                xa9Var2 = xa9Var;
            }
            return ey2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    k0f.b(obj);
                    return new t63(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (fl7) this.c;
                xa9Var4 = (xa9) this.b;
                ua9Var3 = (ua9) this.a;
                k0f.b(obj);
                obj2 = obj4;
                try {
                    ua9Var3.a = true;
                    ((hl7) obj2).f(null);
                    Object obj5 = xa9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ns5 c = x83Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != ey2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new t63(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return ey2Var;
                } catch (Throwable th) {
                    ((hl7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            a83Var = (a83) this.d;
            xa9Var3 = (xa9) this.c;
            ua9Var2 = (ua9) this.b;
            fl7Var = (fl7) this.a;
            k0f.b(obj);
            while (it.hasNext()) {
                ft4 ft4Var = (ft4) it.next();
                this.a = fl7Var;
                this.b = ua9Var2;
                this.c = xa9Var3;
                this.d = a83Var;
                this.e = it;
                this.h = (byte) 2;
                if (ft4Var.invoke(a83Var, this) == ey2Var) {
                    break;
                }
            }
            xa9Var2 = xa9Var3;
            ua9Var = ua9Var2;
            hl7Var = fl7Var;
            hbaVar.c = null;
            this.a = ua9Var;
            this.b = xa9Var2;
            this.c = hl7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            hl7Var2 = (hl7) hl7Var;
            if (hl7Var2.d(this) != ey2Var) {
                xa9Var4 = xa9Var2;
                ua9Var3 = ua9Var;
                obj2 = hl7Var2;
                ua9Var3.a = true;
                ((hl7) obj2).f(null);
                Object obj52 = xa9Var4.a;
                if (obj52 == null) {
                }
                ns5 c2 = x83Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != ey2Var) {
                }
            }
            return ey2Var;
        }
        xa9Var = (xa9) this.d;
        xa9Var2 = (xa9) this.c;
        ua9Var = (ua9) this.b;
        hl7Var = (fl7) this.a;
        k0f.b(obj);
        xa9Var.a = ((t63) obj).b;
        a83 a83Var2 = new a83(hl7Var, ua9Var, xa9Var2, x83Var);
        List list = (List) hbaVar.c;
        if (list != null) {
            it = list.iterator();
            fl7Var = hl7Var;
            ua9Var2 = ua9Var;
            xa9Var3 = xa9Var2;
            a83Var = a83Var2;
            while (it.hasNext()) {
            }
            xa9Var2 = xa9Var3;
            ua9Var = ua9Var2;
            hl7Var = fl7Var;
        }
        hbaVar.c = null;
        this.a = ua9Var;
        this.b = xa9Var2;
        this.c = hl7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        hl7Var2 = (hl7) hl7Var;
        if (hl7Var2.d(this) != ey2Var) {
        }
        return ey2Var;
    }
}

// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s93 extends dob implements ww4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ oa3 n;
    public final /* synthetic */ ewf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s93(oa3 oa3Var, ewf ewfVar, uy2 uy2Var) {
        super(1, uy2Var);
        this.n = oa3Var;
        this.r = ewfVar;
    }

    @Override // oh0
    public final uy2 create(uy2 uy2Var) {
        return new s93(this.n, this.r, uy2Var);
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        return ((s93) create((uy2) obj)).invokeSuspend(j4f.a);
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
        mq7 oq7Var;
        rg9 rg9Var;
        ug9 ug9Var;
        ug9 ug9Var2;
        Iterator it;
        mq7 mq7Var;
        rg9 rg9Var2;
        ug9 ug9Var3;
        r93 r93Var;
        oq7 oq7Var2;
        ug9 ug9Var4;
        rg9 rg9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        ewf ewfVar = this.r;
        oa3 oa3Var = this.n;
        qz2 qz2Var = qz2.a;
        if (b2 == 0) {
            gwh.b(obj);
            oq7Var = new oq7();
            rg9Var = new rg9();
            ug9Var = new ug9();
            this.a = oq7Var;
            this.b = rg9Var;
            this.c = ug9Var;
            this.d = ug9Var;
            this.h = (byte) 1;
            obj = oa3Var.h(true, this);
            if (obj != qz2Var) {
                ug9Var2 = ug9Var;
            }
            return qz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    gwh.b(obj);
                    return new k83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (mq7) this.c;
                ug9Var4 = (ug9) this.b;
                rg9Var3 = (rg9) this.a;
                gwh.b(obj);
                obj2 = obj4;
                try {
                    rg9Var3.a = true;
                    ((oq7) obj2).f(null);
                    Object obj5 = ug9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ny5 c = oa3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != qz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new k83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return qz2Var;
                } catch (Throwable th) {
                    ((oq7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            r93Var = (r93) this.d;
            ug9Var3 = (ug9) this.c;
            rg9Var2 = (rg9) this.b;
            mq7Var = (mq7) this.a;
            gwh.b(obj);
            while (it.hasNext()) {
                kx4 kx4Var = (kx4) it.next();
                this.a = mq7Var;
                this.b = rg9Var2;
                this.c = ug9Var3;
                this.d = r93Var;
                this.e = it;
                this.h = (byte) 2;
                if (kx4Var.invoke(r93Var, this) == qz2Var) {
                    break;
                }
            }
            ug9Var2 = ug9Var3;
            rg9Var = rg9Var2;
            oq7Var = mq7Var;
            ewfVar.d = null;
            this.a = rg9Var;
            this.b = ug9Var2;
            this.c = oq7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            oq7Var2 = (oq7) oq7Var;
            if (oq7Var2.d(this) != qz2Var) {
                ug9Var4 = ug9Var2;
                rg9Var3 = rg9Var;
                obj2 = oq7Var2;
                rg9Var3.a = true;
                ((oq7) obj2).f(null);
                Object obj52 = ug9Var4.a;
                if (obj52 == null) {
                }
                ny5 c2 = oa3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != qz2Var) {
                }
            }
            return qz2Var;
        }
        ug9Var = (ug9) this.d;
        ug9Var2 = (ug9) this.c;
        rg9Var = (rg9) this.b;
        oq7Var = (mq7) this.a;
        gwh.b(obj);
        ug9Var.a = ((k83) obj).b;
        r93 r93Var2 = new r93(oq7Var, rg9Var, ug9Var2, oa3Var);
        List list = (List) ewfVar.d;
        if (list != null) {
            it = list.iterator();
            mq7Var = oq7Var;
            rg9Var2 = rg9Var;
            ug9Var3 = ug9Var2;
            r93Var = r93Var2;
            while (it.hasNext()) {
            }
            ug9Var2 = ug9Var3;
            rg9Var = rg9Var2;
            oq7Var = mq7Var;
        }
        ewfVar.d = null;
        this.a = rg9Var;
        this.b = ug9Var2;
        this.c = oq7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        oq7Var2 = (oq7) oq7Var;
        if (oq7Var2.d(this) != qz2Var) {
        }
        return qz2Var;
    }
}

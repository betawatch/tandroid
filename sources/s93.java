// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class s93 extends ulb implements nu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ oa3 n;
    public final /* synthetic */ hea r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s93(oa3 oa3Var, hea heaVar, xy2 xy2Var) {
        super(1, xy2Var);
        this.n = oa3Var;
        this.r = heaVar;
    }

    @Override // og0
    public final xy2 create(xy2 xy2Var) {
        return new s93(this.n, this.r, xy2Var);
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        return ((s93) create((xy2) obj)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xn7 zn7Var;
        wd9 wd9Var;
        zd9 zd9Var;
        zd9 zd9Var2;
        Iterator it;
        xn7 xn7Var;
        wd9 wd9Var2;
        zd9 zd9Var3;
        r93 r93Var;
        zn7 zn7Var2;
        zd9 zd9Var4;
        wd9 wd9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        hea heaVar = this.r;
        oa3 oa3Var = this.n;
        tz2 tz2Var = tz2.a;
        if (b2 == 0) {
            j4f.b(obj);
            zn7Var = new zn7();
            wd9Var = new wd9();
            zd9Var = new zd9();
            this.a = zn7Var;
            this.b = wd9Var;
            this.c = zd9Var;
            this.d = zd9Var;
            this.h = (byte) 1;
            obj = oa3Var.h(true, this);
            if (obj != tz2Var) {
                zd9Var2 = zd9Var;
            }
            return tz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    j4f.b(obj);
                    return new k83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (xn7) this.c;
                zd9Var4 = (zd9) this.b;
                wd9Var3 = (wd9) this.a;
                j4f.b(obj);
                obj2 = obj4;
                try {
                    wd9Var3.a = true;
                    ((zn7) obj2).f(null);
                    Object obj5 = zd9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    jv5 c = oa3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != tz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new k83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return tz2Var;
                } catch (Throwable th) {
                    ((zn7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            r93Var = (r93) this.d;
            zd9Var3 = (zd9) this.c;
            wd9Var2 = (wd9) this.b;
            xn7Var = (xn7) this.a;
            j4f.b(obj);
            while (it.hasNext()) {
                bv4 bv4Var = (bv4) it.next();
                this.a = xn7Var;
                this.b = wd9Var2;
                this.c = zd9Var3;
                this.d = r93Var;
                this.e = it;
                this.h = (byte) 2;
                if (bv4Var.invoke(r93Var, this) == tz2Var) {
                    break;
                }
            }
            zd9Var2 = zd9Var3;
            wd9Var = wd9Var2;
            zn7Var = xn7Var;
            heaVar.c = null;
            this.a = wd9Var;
            this.b = zd9Var2;
            this.c = zn7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            zn7Var2 = (zn7) zn7Var;
            if (zn7Var2.d(this) != tz2Var) {
                zd9Var4 = zd9Var2;
                wd9Var3 = wd9Var;
                obj2 = zn7Var2;
                wd9Var3.a = true;
                ((zn7) obj2).f(null);
                Object obj52 = zd9Var4.a;
                if (obj52 == null) {
                }
                jv5 c2 = oa3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != tz2Var) {
                }
            }
            return tz2Var;
        }
        zd9Var = (zd9) this.d;
        zd9Var2 = (zd9) this.c;
        wd9Var = (wd9) this.b;
        zn7Var = (xn7) this.a;
        j4f.b(obj);
        zd9Var.a = ((k83) obj).b;
        r93 r93Var2 = new r93(zn7Var, wd9Var, zd9Var2, oa3Var);
        List list = (List) heaVar.c;
        if (list != null) {
            it = list.iterator();
            xn7Var = zn7Var;
            wd9Var2 = wd9Var;
            zd9Var3 = zd9Var2;
            r93Var = r93Var2;
            while (it.hasNext()) {
            }
            zd9Var2 = zd9Var3;
            wd9Var = wd9Var2;
            zn7Var = xn7Var;
        }
        heaVar.c = null;
        this.a = wd9Var;
        this.b = zd9Var2;
        this.c = zn7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        zn7Var2 = (zn7) zn7Var;
        if (zn7Var2.d(this) != tz2Var) {
        }
        return tz2Var;
    }
}

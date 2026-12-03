// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class r93 extends ulb implements mu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ na3 n;
    public final /* synthetic */ hea r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r93(na3 na3Var, hea heaVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.n = na3Var;
        this.r = heaVar;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        return new r93(this.n, this.r, wy2Var);
    }

    @Override // mu4
    public final Object invoke(Object obj) {
        return ((r93) create((wy2) obj)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // ng0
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
        q93 q93Var;
        zn7 zn7Var2;
        zd9 zd9Var4;
        wd9 wd9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        hea heaVar = this.r;
        na3 na3Var = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            k4f.b(obj);
            zn7Var = new zn7();
            wd9Var = new wd9();
            zd9Var = new zd9();
            this.a = zn7Var;
            this.b = wd9Var;
            this.c = zd9Var;
            this.d = zd9Var;
            this.h = (byte) 1;
            obj = na3Var.h(true, this);
            if (obj != sz2Var) {
                zd9Var2 = zd9Var;
            }
            return sz2Var;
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
                    k4f.b(obj);
                    return new j83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (xn7) this.c;
                zd9Var4 = (zd9) this.b;
                wd9Var3 = (wd9) this.a;
                k4f.b(obj);
                obj2 = obj4;
                try {
                    wd9Var3.a = true;
                    ((zn7) obj2).f(null);
                    Object obj5 = zd9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    iv5 c = na3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != sz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new j83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return sz2Var;
                } catch (Throwable th) {
                    ((zn7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            q93Var = (q93) this.d;
            zd9Var3 = (zd9) this.c;
            wd9Var2 = (wd9) this.b;
            xn7Var = (xn7) this.a;
            k4f.b(obj);
            while (it.hasNext()) {
                av4 av4Var = (av4) it.next();
                this.a = xn7Var;
                this.b = wd9Var2;
                this.c = zd9Var3;
                this.d = q93Var;
                this.e = it;
                this.h = (byte) 2;
                if (av4Var.invoke(q93Var, this) == sz2Var) {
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
            if (zn7Var2.d(this) != sz2Var) {
                zd9Var4 = zd9Var2;
                wd9Var3 = wd9Var;
                obj2 = zn7Var2;
                wd9Var3.a = true;
                ((zn7) obj2).f(null);
                Object obj52 = zd9Var4.a;
                if (obj52 == null) {
                }
                iv5 c2 = na3Var.c();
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
        zd9Var = (zd9) this.d;
        zd9Var2 = (zd9) this.c;
        wd9Var = (wd9) this.b;
        zn7Var = (xn7) this.a;
        k4f.b(obj);
        zd9Var.a = ((j83) obj).b;
        q93 q93Var2 = new q93(zn7Var, wd9Var, zd9Var2, na3Var);
        List list = (List) heaVar.c;
        if (list != null) {
            it = list.iterator();
            xn7Var = zn7Var;
            wd9Var2 = wd9Var;
            zd9Var3 = zd9Var2;
            q93Var = q93Var2;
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
        if (zn7Var2.d(this) != sz2Var) {
        }
        return sz2Var;
    }
}

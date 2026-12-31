// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e83 extends ajb implements hu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ a93 n;
    public final /* synthetic */ r7g r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e83(a93 a93Var, r7g r7gVar, hx2 hx2Var) {
        super(1, hx2Var);
        this.n = a93Var;
        this.r = r7gVar;
    }

    @Override // ih0
    public final hx2 create(hx2 hx2Var) {
        return new e83(this.n, this.r, hx2Var);
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        return ((e83) create((hx2) obj)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        mn7 on7Var;
        zc9 zc9Var;
        cd9 cd9Var;
        cd9 cd9Var2;
        Iterator it;
        mn7 mn7Var;
        zc9 zc9Var2;
        cd9 cd9Var3;
        d83 d83Var;
        on7 on7Var2;
        cd9 cd9Var4;
        zc9 zc9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        r7g r7gVar = this.r;
        a93 a93Var = this.n;
        dy2 dy2Var = dy2.a;
        if (b2 == 0) {
            x7i.b(obj);
            on7Var = new on7();
            zc9Var = new zc9();
            cd9Var = new cd9();
            this.a = on7Var;
            this.b = zc9Var;
            this.c = cd9Var;
            this.d = cd9Var;
            this.h = (byte) 1;
            obj = a93Var.h(true, this);
            if (obj != dy2Var) {
                cd9Var2 = cd9Var;
            }
            return dy2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    x7i.b(obj);
                    return new w63(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (mn7) this.c;
                cd9Var4 = (cd9) this.b;
                zc9Var3 = (zc9) this.a;
                x7i.b(obj);
                obj2 = obj4;
                try {
                    zc9Var3.a = true;
                    ((on7) obj2).f(null);
                    Object obj5 = cd9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ev5 c = a93Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != dy2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new w63(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return dy2Var;
                } catch (Throwable th) {
                    ((on7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            d83Var = (d83) this.d;
            cd9Var3 = (cd9) this.c;
            zc9Var2 = (zc9) this.b;
            mn7Var = (mn7) this.a;
            x7i.b(obj);
            while (it.hasNext()) {
                vu4 vu4Var = (vu4) it.next();
                this.a = mn7Var;
                this.b = zc9Var2;
                this.c = cd9Var3;
                this.d = d83Var;
                this.e = it;
                this.h = (byte) 2;
                if (vu4Var.invoke(d83Var, this) == dy2Var) {
                    break;
                }
            }
            cd9Var2 = cd9Var3;
            zc9Var = zc9Var2;
            on7Var = mn7Var;
            r7gVar.c = null;
            this.a = zc9Var;
            this.b = cd9Var2;
            this.c = on7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            on7Var2 = (on7) on7Var;
            if (on7Var2.d(this) != dy2Var) {
                cd9Var4 = cd9Var2;
                zc9Var3 = zc9Var;
                obj2 = on7Var2;
                zc9Var3.a = true;
                ((on7) obj2).f(null);
                Object obj52 = cd9Var4.a;
                if (obj52 == null) {
                }
                ev5 c2 = a93Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != dy2Var) {
                }
            }
            return dy2Var;
        }
        cd9Var = (cd9) this.d;
        cd9Var2 = (cd9) this.c;
        zc9Var = (zc9) this.b;
        on7Var = (mn7) this.a;
        x7i.b(obj);
        cd9Var.a = ((w63) obj).b;
        d83 d83Var2 = new d83(on7Var, zc9Var, cd9Var2, a93Var);
        List list = (List) r7gVar.c;
        if (list != null) {
            it = list.iterator();
            mn7Var = on7Var;
            zc9Var2 = zc9Var;
            cd9Var3 = cd9Var2;
            d83Var = d83Var2;
            while (it.hasNext()) {
            }
            cd9Var2 = cd9Var3;
            zc9Var = zc9Var2;
            on7Var = mn7Var;
        }
        r7gVar.c = null;
        this.a = zc9Var;
        this.b = cd9Var2;
        this.c = on7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        on7Var2 = (on7) on7Var;
        if (on7Var2.d(this) != dy2Var) {
        }
        return dy2Var;
    }
}

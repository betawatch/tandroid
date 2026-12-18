// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tb3 extends gyb implements xz4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ pc3 n;
    public final /* synthetic */ zpa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb3(pc3 pc3Var, zpa zpaVar, v03 v03Var) {
        super(1, v03Var);
        this.n = pc3Var;
        this.r = zpaVar;
    }

    @Override // jh0
    public final v03 create(v03 v03Var) {
        return new tb3(this.n, this.r, v03Var);
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        return ((tb3) create((v03) obj)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        jw7 lw7Var;
        jo9 jo9Var;
        mo9 mo9Var;
        mo9 mo9Var2;
        Iterator it;
        jw7 jw7Var;
        jo9 jo9Var2;
        mo9 mo9Var3;
        sb3 sb3Var;
        lw7 lw7Var2;
        mo9 mo9Var4;
        jo9 jo9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        zpa zpaVar = this.r;
        pc3 pc3Var = this.n;
        r13 r13Var = r13.a;
        if (b2 == 0) {
            wjf.b(obj);
            lw7Var = new lw7();
            jo9Var = new jo9();
            mo9Var = new mo9();
            this.a = lw7Var;
            this.b = jo9Var;
            this.c = mo9Var;
            this.d = mo9Var;
            this.h = (byte) 1;
            obj = pc3Var.h(true, this);
            if (obj != r13Var) {
                mo9Var2 = mo9Var;
            }
            return r13Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    wjf.b(obj);
                    return new la3(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (jw7) this.c;
                mo9Var4 = (mo9) this.b;
                jo9Var3 = (jo9) this.a;
                wjf.b(obj);
                obj2 = obj4;
                try {
                    jo9Var3.a = true;
                    ((lw7) obj2).f(null);
                    Object obj5 = mo9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    c36 c = pc3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != r13Var) {
                        obj = b;
                        obj3 = obj5;
                        return new la3(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return r13Var;
                } catch (Throwable th) {
                    ((lw7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            sb3Var = (sb3) this.d;
            mo9Var3 = (mo9) this.c;
            jo9Var2 = (jo9) this.b;
            jw7Var = (jw7) this.a;
            wjf.b(obj);
            while (it.hasNext()) {
                l05 l05Var = (l05) it.next();
                this.a = jw7Var;
                this.b = jo9Var2;
                this.c = mo9Var3;
                this.d = sb3Var;
                this.e = it;
                this.h = (byte) 2;
                if (l05Var.invoke(sb3Var, this) == r13Var) {
                    break;
                }
            }
            mo9Var2 = mo9Var3;
            jo9Var = jo9Var2;
            lw7Var = jw7Var;
            zpaVar.d = null;
            this.a = jo9Var;
            this.b = mo9Var2;
            this.c = lw7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            lw7Var2 = (lw7) lw7Var;
            if (lw7Var2.d(this) != r13Var) {
                mo9Var4 = mo9Var2;
                jo9Var3 = jo9Var;
                obj2 = lw7Var2;
                jo9Var3.a = true;
                ((lw7) obj2).f(null);
                Object obj52 = mo9Var4.a;
                if (obj52 == null) {
                }
                c36 c2 = pc3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != r13Var) {
                }
            }
            return r13Var;
        }
        mo9Var = (mo9) this.d;
        mo9Var2 = (mo9) this.c;
        jo9Var = (jo9) this.b;
        lw7Var = (jw7) this.a;
        wjf.b(obj);
        mo9Var.a = ((la3) obj).b;
        sb3 sb3Var2 = new sb3(lw7Var, jo9Var, mo9Var2, pc3Var);
        List list = (List) zpaVar.d;
        if (list != null) {
            it = list.iterator();
            jw7Var = lw7Var;
            jo9Var2 = jo9Var;
            mo9Var3 = mo9Var2;
            sb3Var = sb3Var2;
            while (it.hasNext()) {
            }
            mo9Var2 = mo9Var3;
            jo9Var = jo9Var2;
            lw7Var = jw7Var;
        }
        zpaVar.d = null;
        this.a = jo9Var;
        this.b = mo9Var2;
        this.c = lw7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        lw7Var2 = (lw7) lw7Var;
        if (lw7Var2.d(this) != r13Var) {
        }
        return r13Var;
    }
}
